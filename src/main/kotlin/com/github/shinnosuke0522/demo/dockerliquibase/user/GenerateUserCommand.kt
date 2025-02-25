package com.github.shinnosuke0522.demo.dockerliquibase.user

import com.fasterxml.jackson.annotation.JsonFormat
import java.time.LocalDate

data class GenerateUserCommand(
    val username: String,
    @JsonFormat(pattern = "yyyy-MM-dd") val birthdate: LocalDate
)