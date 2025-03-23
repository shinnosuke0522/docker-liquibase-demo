package com.github.shinnosuke0522.demo.dockerliquibase

import com.github.shinnosuke0522.demo.dockerliquibase.config.postgresql.EnablePostgreSQLContainer
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
@EnablePostgreSQLContainer
class DockerLiquibaseDemoApplicationTests {

    @Test
    fun contextLoads() {
    }

}
