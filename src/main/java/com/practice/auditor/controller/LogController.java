package com.practice.auditor.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import com.practice.auditor.model.EventDto;
import com.practice.auditor.service.LogService;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/logs")
public class LogController {
	private final LogService logService;

	public LogController(LogService logService) {
		this.logService = logService;
	}

	@PostMapping
	public ResponseEntity<String> loadLog(@RequestBody EventDto event) {
		logService.readLog(event);
		return ResponseEntity.ok("Log recibido");
	}

	@GetMapping
	public ResponseEntity<EventDto> showLogs() {
		EventDto event = logService.showLog();
		return ResponseEntity.ok(event);
	}
}
