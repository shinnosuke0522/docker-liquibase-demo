package com.github.shinnosuke0522.demo.dockerliquibase.user

import java.time.format.DateTimeFormatter

data class UserDto(
    val code: String,
    val name: String,
    val birthday: String,
) {
    companion object {
        fun fromEntity(entity: User): UserDto {
            val formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
            return UserDto(
                code = entity.code,
                name = entity.username,
                birthday = entity.birthdate.format(formatter)
            )
        }
    }
}