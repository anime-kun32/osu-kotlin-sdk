package com.animekun32.osu

import com.animekun32.osu.credentials.Auth
import com.animekun32.osu.enums.Scopes
import com.animekun32.osu.enums.Version
import com.animekun32.osu.sdk.OsuSDK
import com.animekun32.osu.sdk.OsuSDKSync

class OsuApiProvider {
    companion object {
        private fun buildAuth(): Auth {
            val clientId = requireNotNull(System.getenv("CLIENT_ID")) {
                "CLIENT_ID environment variable is not set"
            }.toInt()
            val clientSecret = requireNotNull(System.getenv("CLIENT_SECRET")) {
                "CLIENT_SECRET environment variable is not set"
            }

            return Auth(clientId, clientSecret).apply {
                redirectUri = "http://localhost:3914"
                scopes = listOf(Scopes.PUBLIC, Scopes.FRIENDS_READ)
                version = Version.V2025_04_10
            }
        }

        val apiAsync: OsuSDK by lazy { buildAuth().createAsync() }

        val apiSync: OsuSDKSync by lazy { buildAuth().createSync() }

        // Alias so Java code calling getApi() keeps working
        val api: OsuSDKSync get() = apiSync
    }
}