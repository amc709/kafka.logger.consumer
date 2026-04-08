package com.amc.kafka.logger.consumer.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LoggerConsumerService {

	@KafkaListener(topics = "logger-topic", groupId = "user-group")
	public void consumeMessage(String message) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
		System.out.println("[" + dtf.format(LocalDateTime.now()) + "] INFO: " + message);
	}
}
