package com.garaja.springboot.service_a;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "processing_log")
@Data
public class ProcessingLog {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;

    private String inputText;

    private String outputText;

    private Instant createdAt = Instant.now();
}

