package com.github.shinnosuke0522.demo.dockerliquibase.user

import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class UserServiceTest {
    private lateinit var userService: UserService
    private lateinit var userRepository: UserRepository

    @BeforeEach
    fun setUp() {
        userRepository = mockk<UserRepository>()
        userService = UserService(userRepository)
    }

    @Test
    fun shouldCreateUser() {
        coEvery { userRepository.save(any()) } returns mockk()

        val command = GenerateUserCommand(
            username = "John Doe",
            birthdate = LocalDate.of(2012, 3, 11)
        )
        userService.registerUser(command)

        coVerify(exactly = 1) {
            userRepository.save(
                withArg {
                    it.name.shouldBe(command.username)
                    it.birthdate.shouldBe(command.birthdate)
                }
            )
        }
    }

    @Test
    fun shouldFindUserByCode() {
        val mockUser = mockk<User>() {
            coEvery { code } returns UUID.randomUUID().toString()
            coEvery { name } returns "John Doe"
            coEvery { birthdate } returns LocalDate.of(2012, 3, 11)
        }
        coEvery { userRepository.findByCode(any()) } returns Optional.of(mockUser)

        val actual = userService.findUserByCode(UUID.randomUUID().toString())

        actual.shouldNotBeNull()
        actual.name.shouldBe(mockUser.name)
        actual.birthDate.shouldBe(
            mockUser.birthdate.format(DateTimeFormatter.ISO_DATE)
        )
    }
}