package com.joao.Pragma_System.controllers;

import com.joao.Pragma_System.dto.StatusResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api")
public class StatusController {

    @GetMapping("/status")
    public ResponseEntity<StatusResponse> getStatus() {
        StatusResponse response = new StatusResponse(
            "UP",
            "1.0.0",
            Instant.now().toString()
        );
        return ResponseEntity.ok(response);
    }
}
