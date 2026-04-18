package com.practice.auditor.service;

import com.practice.auditor.model.EventDto;

public interface LogService {

	public void readLog(EventDto event);

	public EventDto showLog();
}
