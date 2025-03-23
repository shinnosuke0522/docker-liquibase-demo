package com.github.shinnosuke0522.demo.dockerliquibase.config

import com.github.shinnosuke0522.demo.dockerliquibase.config.postgresql.EnablePostgreSQLContainer
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EnablePostgreSQLContainer
annotation class SpringBootIntegrationTest
