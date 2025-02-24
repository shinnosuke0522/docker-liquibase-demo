package com.github.shinnosuke0522.demo.dockerliquibase

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<DockerLiquibaseDemoApplication>().with(TestcontainersConfiguration::class).run(*args)
}
