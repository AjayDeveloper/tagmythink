package com.perseverance.tagmythink.util

import com.perseverance.tagmythink.dto.UserDTO
import com.perseverance.tagmythink.entity.EntityUser


fun entityUserList() = listOf(
    EntityUser(
        null, "Tejaswini", "Panchal",
        "Tejaswinipanchal@gmail.com", "8805321357", "Tejaswini@123",
        "Tejaswini@123", "Parent", false
    ),
    EntityUser(
        null, "Ajay", "Panchal",
        "panchalajay89@gmail.com", "8805321357", "Ajay@123",
        "Ajay@123", "Parent", false
    ),
    EntityUser(
        null, "Urvi", "Panchal",
        "Urvi@gmail.com", "8805321357", "Urvi@123",
        "Urvi@123", "Parent", false
    )
)

