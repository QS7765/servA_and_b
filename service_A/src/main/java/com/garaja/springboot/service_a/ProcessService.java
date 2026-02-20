package com.garaja.springboot.service_a;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.UUID;

@Service
public class ProcessService {

    private final ProcessingLogRepository logRepository;
    private final RestTemplate restTemplate;

    @Value("${internal.token}")
    private String internalToken;

    public ProcessService(ProcessingLogRepository logRepository) {

        this.logRepository = logRepository;
        this.restTemplate = new RestTemplate();
    }

    public String process(String userId, String text) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Internal-Token", internalToken);

        HttpEntity<?> request =
                new HttpEntity<>(Map.of("text", text), headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(
                        "http://data-api:8081/api/transform",
                        request,
                        Map.class
                );

        String result = response.getBody()
                .get("result").toString();

        ProcessingLog log = new ProcessingLog();
        log.setUserId(UUID.fromString(userId));
        log.setInputText(text);
        log.setOutputText(result);
        logRepository.save(log);

        return result;
    }
}