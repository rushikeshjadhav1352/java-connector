package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${kafka.bootstrap.servers}")
    private String kafkaBootstrapServers;

    @Value("${kafka.group.id}")
    private String kafkaGroupId;

    @Value("${kafka.security.protocol}")
    private String kafkaSecurityProtocol;

    @Value("${kafka.sasl.mechanism}")
    private String kafkaSaslMechanism;

    @Value("${kafka.sasl.username}")
    private String kafkaSaslUsername;

    @Value("${kafka.sasl.password}")
    private String kafkaSaslPassword;

    @Value("${kafka.auto.offset.reset}")
    private String kafkaAutoOffsetReset;

    @Value("${kafka.topic}")
    private String kafkaTopic;

    @Value("${activemq.broker.url}")
    private String activemqBrokerUrl;

    @Value("${activemq.username}")
    private String activemqUsername;

    @Value("${activemq.password}")
    private String activemqPassword;

    @Value("${activemq.queue}")
    private String activemqQueue;

    // Getters
    public String getKafkaBootstrapServers() { return kafkaBootstrapServers; }
    public String getKafkaGroupId() { return kafkaGroupId; }
    public String getKafkaSecurityProtocol() { return kafkaSecurityProtocol; }
    public String getKafkaSaslMechanism() { return kafkaSaslMechanism; }
    public String getKafkaSaslUsername() { return kafkaSaslUsername; }
    public String getKafkaSaslPassword() { return kafkaSaslPassword; }
    public String getKafkaAutoOffsetReset() { return kafkaAutoOffsetReset; }
    public String getKafkaTopic() { return kafkaTopic; }
    public String getActivemqBrokerUrl() { return activemqBrokerUrl; }
    public String getActivemqUsername() { return activemqUsername; }
    public String getActivemqPassword() { return activemqPassword; }
    public String getActivemqQueue() { return activemqQueue; }
}
