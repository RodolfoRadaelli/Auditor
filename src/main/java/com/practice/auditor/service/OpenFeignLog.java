package com.practice.auditor.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import com.practice.auditor.model.EventDto;

@FeignClient(name = "event-trigger-service")
public interface OpenFeignLog {
	@GetMapping("/api/events/")
	ResponseEntity<EventDto> getMessage();
}
