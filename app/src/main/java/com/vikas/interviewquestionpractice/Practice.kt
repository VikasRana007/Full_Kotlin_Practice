package com.vikas.interviewquestionpractice

import androidx.compose.runtime.Composable
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class User(val name : String)



fun <T> Gson.fromJson(json : String): T {
    return fromJson(json, object : TypeToken<User>() {}.type)
}


//inline fun <reified T> Gson.fromJson(json : String): T {    // this is the purpose of reified
//    return fromJson(json, object : TypeToken<User>() {}.type)
//}

fun main(){
    greeting()
}


fun greeting() {
    val userJson = "{\"name\":\"Vikas\"}"
    //val userType = object : TypeToken<User>() {}.type

    val user = Gson().fromJson<User>(userJson)

    println("User Name is : ${user.name}")

}
