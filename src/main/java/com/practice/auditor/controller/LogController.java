package com.practice.auditor.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import com.practice.auditor.model.EventDto;
import com.practice.auditor.service.LogService;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/logs")
@Tag(name = "Auditor", description = "Endpoint para mostrar los logs de eventos.")
public class LogController {
	private final LogService logService;

	public LogController(LogService logService) {
		this.logService = logService;
	}

	@Operation(summary = "Obtener todos los logs", description = "Retorna un Lista de las acciones realizada.")
	@GetMapping
	public ResponseEntity<List<EventDto>> showLogs() {
		List<EventDto> events = logService.showLog();
		return ResponseEntity.ok(events);
	}
}
