package com.updatesend.demo.updatesend_lab.some

import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/some")
class SomeController(
    private val someService: SomeService
) {

    @PostMapping("/{data}")
    fun produceHighPriority(@PathVariable data: String) {
        someService.updateSend(data)
    }
}