package com.practice.auditor.service;

import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.practice.auditor.model.EventDto;

@Component
public class RabbitReceiver {
	@RabbitListener(queues = "audit.queue")
	public void receive(EventDto event) {
		System.out.println("Consumiendo de RabbitMQ: " + event.getDescription());
	}
}
