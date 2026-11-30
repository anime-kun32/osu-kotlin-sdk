package com.animekun32.enums

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Scopes(val value: String) {
    @SerialName("chat.read") CHAT_READ("chat.read"),
    @SerialName("chat.write") CHAT_WRITE("chat.write"),
    @SerialName("chat.write_manage") CHAT_WRITE_MANAGE("chat.write_manage"),
    @SerialName("delegate") DELEGATE("delegate"),
    @SerialName("forum.write") FORUM_WRITE("forum.write"),
    @SerialName("forum.write_manage") FORUM_WRITE_MANAGE("forum.write_manage"),
    @SerialName("friends.read") FRIENDS_READ("friends.read"),
    @SerialName("group_permissions") GROUP_PERMISSIONS("group_permissions"),
    @SerialName("identify") IDENTIFY("identify"),
    @SerialName("multiplayer.write_manage") MULTIPLAYER_WRITE_MANAGE("multiplayer.write_manage"),
    @SerialName("public") PUBLIC("public"),
}