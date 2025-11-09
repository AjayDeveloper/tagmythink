package com.perseverance.tagmythink.services

import com.perseverance.tagmythink.dto.UserDTO
import com.perseverance.tagmythink.entity.EntityUser
import com.perseverance.tagmythink.repository.UserRepository
import mu.KLogging
import org.springframework.stereotype.Repository
import org.springframework.stereotype.Service

@Service
class UserService(val userRepository: UserRepository) {

    companion object : KLogging()

    fun registerUser(userDTO: UserDTO): UserDTO {
        logger.info("test", "registerUser")
        val userEntity = userDTO.let {
            EntityUser(
                null, it.firstName, it.lastName, it.emaild, it.mobileNumber,
                it.password, it.rePassword, it.userType, it.userStatus
            )
        }
        logger.info("test", "save -userEntity $userEntity")
        userRepository.save(userEntity)
        logger.info("test", "return -UserDTO")
        return userEntity.let {
            UserDTO(
                it.id,
                it.firstName,
                it.lastName,
                it.emaild,
                it.mobileNumber,
                it.password,
                it.rePassword,
                it.userType,
                it.userStatus
            )
        }

    }

    fun getAllUser(): List<UserDTO> {
        return userRepository.findAll()
            .map {
                UserDTO(
                    it.id,
                    it.firstName,
                    it.lastName,
                    it.emaild,
                    it.mobileNumber,
                    it.password,
                    it.rePassword,
                    it.userType,
                    it.userStatus
                )
            }

    }


}