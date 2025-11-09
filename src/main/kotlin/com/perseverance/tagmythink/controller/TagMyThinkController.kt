package com.perseverance.tagmythink.controller



import com.perseverance.tagmythink.dto.UserDTO
import com.perseverance.tagmythink.services.UserService
import mu.KLogging
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/tagmythink/api/user")
class TagMyThinkController(val userService : UserService) {

    companion object : KLogging()

    @PostMapping("/registration")
    @ResponseStatus(HttpStatus.CREATED)
    fun registerUser(@RequestBody userDTO: UserDTO): UserDTO{
        logger.info("test","createUser")
        return userService.registerUser(userDTO)
    }
    @GetMapping("/getalluser")
    fun getAllUser():List<UserDTO> = userService.getAllUser()

}