package com.example.dummyrestapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DummyRestApiApplication

fun main(args: Array<String>) {
	runApplication<DummyRestApiApplication>(*args)
}
