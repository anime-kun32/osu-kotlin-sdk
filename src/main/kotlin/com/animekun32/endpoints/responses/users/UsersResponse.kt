package com.animekun32.endpoints.responses.users

import kotlinx.serialization.Serializable
import com.animekun32.models.users.User

@Serializable
data class UsersResponse(
    val users: List<User>
)