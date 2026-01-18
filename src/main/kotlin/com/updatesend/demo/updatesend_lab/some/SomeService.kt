package com.updatesend.demo.updatesend_lab.some

import com.updatesend.demo.updatesend_lab.producer.EventProducer
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class SomeService(
    private val eventProducer: EventProducer,
    private val someRepository: SomeRepository
) {
    @Transactional
    fun updateSend(data: String) {
        val id = UUID.randomUUID()
        someRepository.save(SomeEntity(id = id, data = data))
        eventProducer.send("[id=$id, data=$data]")
    }
}