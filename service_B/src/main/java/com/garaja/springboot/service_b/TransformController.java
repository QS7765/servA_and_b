package com.garaja.springboot.service_b;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TransformController {

    @Value("${internal.token}")
    private String internalToken;

    @PostMapping("/transform")
    public ResponseEntity<?> transform(
            @RequestHeader(value = "X-Internal-Token", required = false) String token,
            @RequestBody Map<String, String> body
    ) {
        if (token == null || !token.equals(internalToken)) {
            return ResponseEntity.status(403).build();
        }

        String text = body.get("text");
        String result = new StringBuilder(text)
                .reverse()
                .toString()
                .toUpperCase();

        return ResponseEntity.ok(Map.of("result", result));
    }
}