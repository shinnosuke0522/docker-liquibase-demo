package com.github.shinnosuke0522.demo.dockerliquibase.user

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(private val userService: UserService) {

    @GetMapping("/{code}")
    fun getUser(@PathVariable code: String): UserDto {
        return userService.findUserByCode(code)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun generateUser(@RequestBody request: GenerateUserCommand) {
        userService.registerUser(request)
    }

}