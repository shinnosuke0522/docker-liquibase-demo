package com.github.shinnosuke0522.demo.dockerliquibase.config

import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import

/**
 * Springのコンテキストを使用して単体テストを行うためのアノテーション。
 * あくまでUnitTestなのでプロセス外依存は全てMock化する前提としている。
 * スライステストで十分だと思うが必要になるケースもありそう、
 * かつ今回はデモなのでこちらを利用するようにする。
 */
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@EnableAutoConfiguration(
    exclude = [
        DataSourceAutoConfiguration::class,
        HibernateJpaAutoConfiguration::class,
        LiquibaseAutoConfiguration::class,
        JpaRepositoriesAutoConfiguration::class
    ]
)
@Import(DataSourceAutoConfiguration::class)
annotation class SpringBootUnitTest()
