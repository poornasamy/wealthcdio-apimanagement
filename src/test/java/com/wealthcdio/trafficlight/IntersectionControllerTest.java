package com.wealthcdio.trafficlight;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class IntersectionControllerTest {

    private IntersectionController controller;

    @BeforeEach
    void setUp() {
        controller = new IntersectionController();
    }

    @Test
    void newIntersection_allLightsAreRed() {
        IntersectionState state = controller.getState();
        assertEquals(LightColor.RED, state.getColorFor(Direction.NORTH_SOUTH));
        assertEquals(LightColor.RED, state.getColorFor(Direction.EAST_WEST));
    }

    @Test
    void changeLight_updatesSpecificDirection() {
        controller.changeLight(Direction.NORTH_SOUTH, LightColor.GREEN);
        IntersectionState state = controller.getState();
        assertEquals(LightColor.GREEN, state.getColorFor(Direction.NORTH_SOUTH));
        assertEquals(LightColor.RED, state.getColorFor(Direction.EAST_WEST));
    }

    @Test
    void changeLight_preventsConflictingGreens() {
        controller.changeLight(Direction.NORTH_SOUTH, LightColor.GREEN);
        
        assertThrows(ConflictingDirectionException.class, () -> {
            controller.changeLight(Direction.EAST_WEST, LightColor.GREEN);
        });
    }

    @Test
    void changeLight_allowsYellowWhenOtherIsGreen() {
        controller.changeLight(Direction.NORTH_SOUTH, LightColor.GREEN);
        assertDoesNotThrow(() -> {
            controller.changeLight(Direction.EAST_WEST, LightColor.YELLOW);
        });
    }

    @Test
    void pause_stopsOperation() {
        controller.pause();
        assertTrue(controller.isPaused());
    }

    @Test
    void resume_restartsOperation() {
        controller.pause();
        controller.resume();
        assertFalse(controller.isPaused());
    }

    @Test
    void changeLight_whenPaused_throwsException() {
        controller.pause();
        assertThrows(OperationPausedException.class, () -> {
            controller.changeLight(Direction.NORTH_SOUTH, LightColor.GREEN);
        });
    }

    @Test
    void getHistory_returnsAllTransitions() {
        controller.changeLight(Direction.NORTH_SOUTH, LightColor.GREEN);
        controller.changeLight(Direction.NORTH_SOUTH, LightColor.YELLOW);
        
        var history = controller.getHistory();
        assertTrue(history.size() >= 2);
    }
}
