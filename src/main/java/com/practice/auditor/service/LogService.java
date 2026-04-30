package com.practice.auditor.service;

import com.practice.auditor.model.EventDto;
import java.util.List;

public interface LogService {

	public void readLog(EventDto event);

	public List<EventDto> showLog();

	public void readLog();
}
