package com.updatesend.demo.updatesend_lab.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

const val EVENT_TOPIC = "some-event-topic"

@Configuration
class KafkaConfig {
    @Bean
    fun eventTopic(): NewTopic {
        return TopicBuilder.name(EVENT_TOPIC)
            .partitions(1)
            .replicas(1)
            .build()
    }
}