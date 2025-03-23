package com.github.shinnosuke0522.demo.dockerliquibase.user

import com.github.shinnosuke0522.demo.dockerliquibase.config.SpringBootIntegrationTest
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import jakarta.persistence.EntityNotFoundException
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.jdbc.Sql
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.util.*

@SpringBootIntegrationTest
@Transactional
@Sql(
    scripts = ["classpath:test-case/user/sql/user-test-data.sql"],
    executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class UserServiceIntegrationTest {
    @Autowired
    private lateinit var userService: UserService

    @Autowired
    private lateinit var userRepository: UserRepository

    @Test
    fun `should return a dto object when matched user record found`() {
        val expected = UserDto(
            code = "13eb07ae-1c8e-9f29-fe1f-b49b7c0df64d",
            name = "Johh3",
            birthDate = "2003-05-23"
        )
        val actual = userService.findUserByCode("13eb07ae-1c8e-9f29-fe1f-b49b7c0df64d")

        actual shouldBe expected
    }

    @Test
    fun `should throw exception when user does not exist`() {
        shouldThrow<EntityNotFoundException> {
            userService.findUserByCode(
                UUID.randomUUID().toString(),
            )
        }
    }

    @Test
    fun registerUserTest() {
        val command = GenerateUserCommand(
            username = "John Doe",
            birthdate = LocalDate.now(),
        )

        val newUserId = userService.registerUser(command)
        val newUser = userRepository.findById(newUserId)

        newUser.ifPresentOrElse(
            {
                it.name shouldBe command.username
                it.birthdate shouldBe command.birthdate
            },
            {
                throw IllegalStateException("User with id $newUserId not found.")
            }
        )
    }
}
