package pe.edu.idat.app_log_kafka_consumer.controller;


import pe.edu.idat.app_log_kafka_consumer.model.LogMessage;
import pe.edu.idat.app_log_kafka_consumer.service.KafkaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class controller {

    private final KafkaService logConsumerService;

    public controller(KafkaService logConsumerService) {
        this.logConsumerService = logConsumerService;
    }

    @GetMapping("/api/logs")
    public List<LogMessage> getLogs() {
        return logConsumerService.getLogs();
    }
}