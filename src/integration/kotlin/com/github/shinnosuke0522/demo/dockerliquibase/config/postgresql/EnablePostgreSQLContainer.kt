package com.github.shinnosuke0522.demo.dockerliquibase.config.postgresql

import org.springframework.context.annotation.Import
import org.springframework.test.context.TestPropertySource
import org.testcontainers.junit.jupiter.Testcontainers

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Testcontainers
@Import(PostgreSQLContainerConfiguration::class)
@TestPropertySource(
    properties = [
        "spring.flyway.enabled=true",
    ]
)
annotation class EnablePostgreSQLContainer
