package com.practice.auditor.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import com.practice.auditor.model.EventDto;
import com.practice.auditor.service.LogService;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogController {
	private final LogService logService;

	public LogController(LogService logService) {
		this.logService = logService;
	}

	@GetMapping
	public ResponseEntity<List<EventDto>> showLogs() {
		List<EventDto> events = logService.showLog();
		return ResponseEntity.ok(events);
	}
}
