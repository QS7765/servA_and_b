package com.garaja.springboot.service_a;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProcessingLogRepository
        extends JpaRepository<ProcessingLog, UUID> {
}