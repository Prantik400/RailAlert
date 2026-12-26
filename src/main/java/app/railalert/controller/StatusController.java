package app.railalert.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import app.railalert.dto.StatusResponse;

@RestController
public class StatusController {
	@GetMapping("/api/v1/status")
	public StatusResponse getStatus() {
		return new StatusResponse("RailAlert","UP","Welcome to RailAlert");
	}
}
