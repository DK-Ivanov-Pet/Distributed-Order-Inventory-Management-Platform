package org.study;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class NotificationServiceRunner {
    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceRunner.class);
    }
}