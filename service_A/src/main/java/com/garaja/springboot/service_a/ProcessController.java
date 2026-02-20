package com.garaja.springboot.service_a;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProcessController {

    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping("/process")
    public ResponseEntity<?> process(
            @RequestBody ProcessRequest request,
            Authentication authentication) {

        String userId = authentication.getName();

        String result = processService.process(
                userId,
                request.getText()
        );

        return ResponseEntity.ok(Map.of("result", result));
    }
}
