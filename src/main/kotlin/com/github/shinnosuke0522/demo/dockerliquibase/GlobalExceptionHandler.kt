package com.github.shinnosuke0522.demo.dockerliquibase

import jakarta.persistence.EntityNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException::class)
    fun notFoundException(e: Exception): ResponseEntity<Any> {
        return ResponseEntity(HttpStatus.NOT_FOUND)
    }
}