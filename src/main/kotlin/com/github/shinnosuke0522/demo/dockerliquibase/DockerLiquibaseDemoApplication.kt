package com.github.shinnosuke0522.demo.dockerliquibase

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DockerLiquibaseDemoApplication

fun main(args: Array<String>) {
    runApplication<DockerLiquibaseDemoApplication>(*args)
}
