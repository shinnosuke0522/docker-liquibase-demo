package com.github.shinnosuke0522.demo.dockerliquibase.user

import com.fasterxml.jackson.databind.ObjectMapper
import com.github.shinnosuke0522.demo.dockerliquibase.config.SpringBootUnitTest
import com.ninjasquad.springmockk.MockkBean
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import jakarta.persistence.EntityNotFoundException
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

@SpringBootUnitTest
class UserControllerTest {
    @Autowired
    lateinit var mvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    @MockkBean
    lateinit var userService: UserService

    @Test
    fun `should return 200 with specified user`() {
        val expectedCode = UUID.randomUUID()
        val expectedBirthDate = LocalDate.of(2000, 1, 1)
        val expectedUserData = mockk<UserDto> {
            coEvery { this@mockk.code } returns expectedCode.toString()
            coEvery { this@mockk.name } returns "John Doe"
            coEvery { this@mockk.birthDate } returns expectedBirthDate.format(DateTimeFormatter.ISO_DATE)
        }
        coEvery { userService.findUserByCode(expectedCode.toString()) } returns expectedUserData

        val actualResponseBody =
            mvc.perform(
                MockMvcRequestBuilders
                    .get("/users/$expectedCode")
                    .contentType(APPLICATION_JSON)
            ).andExpect(status().isOk)
                .andExpect(content().contentType(APPLICATION_JSON))
                .andReturn().response.contentAsString
                .let {
                    println(it)
                    objectMapper.readValue(it, UserDto::class.java)
                }

        actualResponseBody shouldBe expectedUserData
    }

    @Test
    fun `should return 404 if the given code does not exist`() {
        val expectedCode = UUID.randomUUID()
        coEvery { userService.findUserByCode(expectedCode.toString()) } throws EntityNotFoundException()

        mvc.perform(
            MockMvcRequestBuilders
                .get("/users/$expectedCode")
                .contentType(APPLICATION_JSON)
        ).andExpect(status().isNotFound)
    }

    @Test
    fun `should return 202 if the user generated successfully`() {
        val command = GenerateUserCommand(
            username = "John Doe",
            birthdate = LocalDate.of(1990, 1, 1),
        )

        coEvery { userService.registerUser(any()) } returns 1
        mvc.perform(
            MockMvcRequestBuilders
                .post("/users")
                .content(objectMapper.writeValueAsString(command))
                .contentType(APPLICATION_JSON)
        ).andExpect(status().isCreated)
    }
}