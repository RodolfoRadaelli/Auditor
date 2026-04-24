package com.practice.auditor.service;

import com.practice.auditor.model.EventDto;
import org.springframework.stereotype.Service;
import com.practice.auditor.repository.EventRepository;
import java.util.List;

@Service
public class LogServiceImpl implements LogService {

	private final EventRepository eventRepository;

	public LogServiceImpl(EventRepository eventRepository) {
		this.eventRepository = eventRepository;
	}

	@Override
	public void readLog(EventDto event) {
		eventRepository.save(event);
	}

	@Override
	public List<EventDto> showLog() {
		return eventRepository.findAll();
	}
}
