package com.github.shinnosuke0522.demo.dockerliquibase.user

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate
import java.util.*

@Entity
@Table(name = "users")
class User(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    val code: String,
    val name: String,
    val birthdate: LocalDate
) {
    companion object {
        fun initialize(username: String, birthdate: LocalDate): User {
            return User(
                code = UUID.randomUUID().toString(),
                name = username,
                birthdate = birthdate
            )
        }
    }
}