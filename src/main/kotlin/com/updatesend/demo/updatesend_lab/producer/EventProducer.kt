package com.updatesend.demo.updatesend_lab.producer

import com.updatesend.demo.updatesend_lab.config.EVENT_TOPIC
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class EventProducer(
    private val kafkaTemplate: KafkaTemplate<String, String>,
) {
    fun send(data: String) {
        kafkaTemplate.send(EVENT_TOPIC, data)
    }
}