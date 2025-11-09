package com.perseverance.tagmythink.repository

import com.perseverance.tagmythink.dto.UserDTO
import com.perseverance.tagmythink.entity.EntityUser

import org.springframework.data.repository.CrudRepository

interface UserRepository : CrudRepository<EntityUser, Int> {

}
