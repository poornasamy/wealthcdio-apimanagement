package com.wealthcdio.trafficlight;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/intersection")
public class IntersectionRestController {

    private final IntersectionController controller = new IntersectionController();

    @GetMapping("/state")
    public IntersectionState getState() {
        return controller.getState();
    }

    @PostMapping("/change")
    public ResponseEntity<String> changeLight(@RequestBody ChangeLightRequest request) {
        try {
            controller.changeLight(request.direction(), request.color());
            return ResponseEntity.ok("Light changed successfully");
        } catch (ConflictingDirectionException | OperationPausedException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/pause")
    public ResponseEntity<String> pause() {
        controller.pause();
        return ResponseEntity.ok("Operation paused");
    }

    @PostMapping("/resume")
    public ResponseEntity<String> resume() {
        controller.resume();
        return ResponseEntity.ok("Operation resumed");
    }

    @GetMapping("/history")
    public List<LightTransition> getHistory() {
        return controller.getHistory();
    }
}

record ChangeLightRequest(Direction direction, LightColor color) {}
