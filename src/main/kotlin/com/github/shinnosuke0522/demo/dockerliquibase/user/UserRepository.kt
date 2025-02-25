package com.github.shinnosuke0522.demo.dockerliquibase.user

import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository : JpaRepository<User, Long> {
    fun findByCode(code: String): Optional<User>
}