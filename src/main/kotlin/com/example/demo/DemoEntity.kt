package com.example.demo

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.SequenceGenerator
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "demos")
data class DemoEntity (
    @Id
    @SequenceGenerator(name = "demo_id_gen", sequenceName = "demo_id_seq", allocationSize = 50)
    @GeneratedValue(generator = "demo_id_gen", strategy = GenerationType.SEQUENCE)
    val id: Long?=null,

    @Column(nullable = false)
    val date: OffsetDateTime? = null,
)