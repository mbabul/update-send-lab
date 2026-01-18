package com.updatesend.demo.updatesend_lab.consumer

import com.updatesend.demo.updatesend_lab.config.EVENT_TOPIC
import mu.KLogging
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class EventConsumer {

    @KafkaListener(topics = [EVENT_TOPIC], groupId = "lab-group-2")
    fun consume(msg: String) {
        logger.info("Consumed $msg")
    }

    companion object : KLogging()
}