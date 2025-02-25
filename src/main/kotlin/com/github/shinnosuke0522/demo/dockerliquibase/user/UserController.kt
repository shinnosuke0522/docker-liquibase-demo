package com.github.shinnosuke0522.demo.dockerliquibase.user

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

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