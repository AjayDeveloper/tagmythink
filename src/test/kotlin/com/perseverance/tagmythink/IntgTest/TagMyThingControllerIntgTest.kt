package com.perseverance.tagmythink.IntgTest

import com.perseverance.tagmythink.dto.UserDTO
import com.perseverance.tagmythink.repository.UserRepository
import com.perseverance.tagmythink.util.entityUserList
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.reactive.server.WebTestClient


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureWebTestClient
class TagMyThingControllerIntgTest {

    @LocalServerPort
    private val port = 0

    @Autowired
    lateinit var webTestClient: WebTestClient

    @Autowired
    lateinit var userRepository: UserRepository

    @BeforeEach
    fun setUp() {
        userRepository.deleteAll()
        val userlistget = entityUserList()
        userRepository.saveAll(userlistget)

    }

    @Test
    fun testRunningServer() {
        println("Server started on port: " + port)
    }

    @Test
    fun testRegisterUser() {
        var userDTO = UserDTO(
            null, "Ajay", "Panchal",
            "panchalajay89@gmail.com", "8805321357", "Ajay@123",
            "Ajay@123", "Parent", false
        )

        val registeredUser = webTestClient
            .post()
            .uri("/tagmythink/api/user/registration")
            .bodyValue(userDTO)
            .exchange()
            .expectStatus().isCreated
            .expectBody(userDTO::class.java)
            .returnResult()
            .responseBody
        Assertions.assertTrue {
            registeredUser!!.id != null
        }

    }

    @Test
    fun testGetAllUser() {
        val userlist = webTestClient
            .get()
            .uri("/tagmythink/api/user/getalluser")
            .exchange()
            .expectStatus().isOk
            .expectBodyList(UserDTO::class.java)
            .returnResult()
            .responseBody
        println("${userlist!!.size}")
        assertEquals(3, userlist!!.size)

    }


}