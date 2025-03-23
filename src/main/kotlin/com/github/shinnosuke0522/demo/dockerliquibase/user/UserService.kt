package com.github.shinnosuke0522.demo.dockerliquibase.user

import jakarta.persistence.EntityNotFoundException
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun findUserByCode(code: String): UserDto {
        return userRepository.findByCode(code)
            .map { UserDto.fromEntity(it) }
            .orElseThrow { EntityNotFoundException() }
    }

    fun registerUser(command: GenerateUserCommand): Long {
        val generatedUser = userRepository.save(
            User.initialize(command.username, command.birthdate)
        )
        return generatedUser.id!!
    }
}