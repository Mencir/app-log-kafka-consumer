package pe.edu.idat.app_log_kafka_consumer.service;

import pe.edu.idat.app_log_kafka_consumer.model.LogMessage;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KafkaService {
    private final List<LogMessage> logs = new ArrayList<>();

    @KafkaListener(topics = "logs_app", groupId = "app-consumidor", containerFactory = "kafkaListenerContainerFactory")
    public void consume(LogMessage logMessage) {
        System.out.println(" Log recibido: " + logMessage);
        logs.add(logMessage);
    }

    public List<LogMessage> getLogs() {
        return logs;
    }
}
