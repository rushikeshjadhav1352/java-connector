package com.example.demo;

import jakarta.jms.Connection;
import jakarta.jms.JMSException;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Properties;
import java.util.UUID;

@Component
public class ConnectionFactory {

    private final AppConfig config;

    public ConnectionFactory(AppConfig config) {
        this.config = config;
    }

    public KafkaConsumer<String, String> createKafkaConsumer() {
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, config.getKafkaBootstrapServers());
        props.put(ConsumerConfig.GROUP_ID_CONFIG, config.getKafkaGroupId() + "-" + UUID.randomUUID());
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer");
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer");
        props.put("security.protocol", config.getKafkaSecurityProtocol());
        props.put("sasl.mechanism", config.getKafkaSaslMechanism());
        props.put("sasl.jaas.config",
                "org.apache.kafka.common.security.plain.PlainLoginModule required " +
                        "username=\"" + config.getKafkaSaslUsername() + "\" " +
                        "password=\"" + config.getKafkaSaslPassword() + "\";");
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, config.getKafkaAutoOffsetReset());

        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props);
        consumer.subscribe(Collections.singletonList(config.getKafkaTopic()));
        return consumer;
    }

    public Connection createActiveMQConnection() throws JMSException {
        ActiveMQConnectionFactory amqFactory = new ActiveMQConnectionFactory(config.getActivemqBrokerUrl());
        amqFactory.setUserName(config.getActivemqUsername());
        amqFactory.setPassword(config.getActivemqPassword());
        return amqFactory.createConnection();
    }
}
