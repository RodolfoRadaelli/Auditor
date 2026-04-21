package com.practice.auditor.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;

@Configuration
public class RabbitConfig {
	@Bean
	public Jackson2JsonMessageConverter messageConverter() {
		return new Jackson2JsonMessageConverter();
	}

	@Bean
	public Queue auditQueue() {
		return new Queue("audit.queue", true);
	}

	@Bean
	public TopicExchange auditExchange() {
		return new TopicExchange("audit.exchange");
	}

	@Bean
	public Binding binding(Queue auditQueue, TopicExchange auditExchange) {
		return BindingBuilder.bind(auditQueue)
				.to(auditExchange)
				.with("audit.routing.key");
	}
}
