package com.practice.auditor.service;

import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.practice.auditor.model.EventDto;
import com.practice.auditor.service.LogService;

@Component
public class RabbitReceiver {
	private final LogService logService;

	public RabbitReceiver(LogService logService) {
		this.logService = logService;
	}

	@RabbitListener(queues = "audit.queue")
	public void receive(EventDto event) {
		System.out.println("Consumiendo de RabbitMQ: " + event.getDescription());
		logService.readLog(event);
	}
}
