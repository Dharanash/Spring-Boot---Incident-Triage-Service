package com.dharan.incident_triage_service.controller;

import java.time.Instant;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/system")
public class SystemController {

    public record ServiceInfo(String service, String status, String thread, Instant timestamp) {}

    @GetMapping("/info")
    public ServiceInfo getServiceInfo() {
        String serviceName = "incident-triage-service";
        String status = "UP";
        String threadName = Thread.currentThread().getName();
        Instant timestamp = Instant.now();

        return new ServiceInfo(serviceName, status, threadName, timestamp);
    }

}
