package com.perseverance.tagmythink.dto

data class UserDTO(
    var id : Int?,
    var firstName : String,
    var lastName :String,
    var emaild :String,
    var mobileNumber:String,
    var password : String,
    var rePassword:String,
    var userType :String,
    var userStatus : Boolean)
