package com.perseverance.tagmythink.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "users")
data class EntityUser(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id : Int?,
    var firstName : String,
    var lastName :String,
    var emaild :String,
    var mobileNumber:String,
    var password : String,
    var rePassword:String,
    var userType :String,
    var userStatus : Boolean
)
