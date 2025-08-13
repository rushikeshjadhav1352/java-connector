package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import jakarta.jms.*;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class KafkaToActiveMQupdate {

    private final ConnectionFactory connectionFactory;
    private final AppConfig config;

    private KafkaConsumer<String, String> consumer;
    private Connection amqConnection;
    private Session amqSession;
    private MessageProducer producer;
    private volatile boolean running = true;

    public KafkaToActiveMQupdate(ConnectionFactory connectionFactory, AppConfig config) {
        this.connectionFactory = connectionFactory;
        this.config = config;
    }

    @PostConstruct
    public void startBridge() {
        try {
            // Create Kafka Consumer and ActiveMQ Connection using helper
            consumer = connectionFactory.createKafkaConsumer();
            amqConnection = connectionFactory.createActiveMQConnection();
            amqConnection.start();

            amqSession = amqConnection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination queue = amqSession.createQueue(config.getActivemqQueue());

            producer = amqSession.createProducer(queue);

            ObjectMapper mapper = new ObjectMapper();

            while (running) {
                var records = consumer.poll(Duration.ofMillis(2000));

                for (var record : records) {
                    String message = record.value();
                    int jsonStart = message.indexOf("{");
                    if (jsonStart > 0) {
                        message = message.substring(jsonStart);
                    }
                    String parsedJson = mapper.writeValueAsString(message);

                    TextMessage amqMessage = amqSession.createTextMessage(parsedJson);
                    producer.send(amqMessage);

                    System.out.println("Sent" + parsedJson);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    @PreDestroy
//    public void stopBridge() {
//        running = false;
//        try {
//            if (consumer != null) consumer.close();
//            if (producer != null) producer.close();
//            if (amqSession != null) amqSession.close();
//            if (amqConnection != null) amqConnection.close();
//            System.out.println("Kafka → ActiveMQ bridge stopped");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}
