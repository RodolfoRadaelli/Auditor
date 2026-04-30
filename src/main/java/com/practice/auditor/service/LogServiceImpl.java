package com.practice.auditor.service;

import com.practice.auditor.model.EventDto;
import org.springframework.stereotype.Service;
import com.practice.auditor.repository.EventRepository;
import java.util.List;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class LogServiceImpl implements LogService {

	private final EventRepository eventRepository;
	private final OpenFeignLog openFeignLog;

	public LogServiceImpl(EventRepository eventRepository, OpenFeignLog openFeignLog) {
		this.eventRepository = eventRepository;
		this.openFeignLog = openFeignLog;
	}

	@Override
	public void readLog(EventDto event) {
		eventRepository.save(event);
	}

	@Override
	public List<EventDto> showLog() {
		return eventRepository.findAll();
	}

	@Override
	@CircuitBreaker(name = "eventTriggerLog", fallbackMethod = "fallbackGetMessage")
	public void readLog() {
		EventDto event = openFeignLog.getMessage().getBody();
		eventRepository.save(event);
	}

	public void fallbackGetMessage(Throwable t) {
		System.out.println("Circuit Breaker activado. Motivo: " + t.getMessage());
	}
}
