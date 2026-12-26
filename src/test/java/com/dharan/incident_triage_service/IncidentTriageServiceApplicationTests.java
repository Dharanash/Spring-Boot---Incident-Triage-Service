package com.dharan.incident_triage_service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.dharan.incident_triage_service.controller.SystemController;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class IncidentTriageServiceApplicationTests {

	@Autowired
	private SystemController systemController;

	@Test
	void contextLoads() {
	}

	@Test
	void systemControllerIsDiscovered() {
		assertNotNull(systemController);
	}
}
