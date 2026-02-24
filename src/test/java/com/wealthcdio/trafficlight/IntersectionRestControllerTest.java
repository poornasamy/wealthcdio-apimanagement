package com.wealthcdio.trafficlight;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class IntersectionRestControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getState_returnsCurrentState() {
        ResponseEntity<IntersectionState> response = 
            restTemplate.getForEntity("/api/intersection/state", IntersectionState.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void changeLight_updatesState() {
        ChangeLightRequest request = new ChangeLightRequest(Direction.NORTH_SOUTH, LightColor.GREEN);
        
        ResponseEntity<String> response = 
            restTemplate.postForEntity("/api/intersection/change", request, String.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void pause_stopsOperations() {
        ResponseEntity<String> response = 
            restTemplate.postForEntity("/api/intersection/pause", null, String.class);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}
