package com.example.demo

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.OffsetDateTime

@RestController
@RequestMapping("/demo")
class DemoController(private val demoRepository: DemoRepository) {

    @PostMapping
    fun saveAll() {
        (1..100).map {
            DemoEntity(date = OffsetDateTime.now())
        }.apply { demoRepository.saveAll(this) }
    }

}