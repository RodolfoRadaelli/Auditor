package com.practice.auditor.service;

import com.practice.auditor.model.EventDto;
import org.springframework.stereotype.Service;

@Service
public class LogServiceImpl implements LogService {

	private EventDto lastEvent = new EventDto();

	@Override
	public void readLog(EventDto event) {
		lastEvent = event;
	}

	@Override
	public EventDto showLog() {

		return lastEvent;
	}
}
