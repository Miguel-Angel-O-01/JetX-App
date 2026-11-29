package com.example.jetx.data.repository

import com.example.jetx.data.model.User
import com.example.jetx.data.remote.SupabaseClientProvider
import com.example.jetx.data.session.SessionManager
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.providers.builtin.IDToken
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class AuthRepositoryImpl {

    private val auth = SupabaseClientProvider.client.auth
    private val profilesTable = SupabaseClientProvider.client.from("profiles")

    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phoneNumber: String,
        country: String,
        city: String,
        address: String,
        passportNumber: String
    ): Result<Unit> = runCatching {
        auth.signUpWith(Email) {
            this.email = email.trim()
            this.password = password.trim()
            data = buildJsonObject {
                put("first_name", firstName.trim())
                put("last_name", lastName.trim())
                put("phone_number", phoneNumber.trim())
                put("country", country.trim())
                put("city", city.trim())
                put("address", address.trim())
                put("passport_number", passportNumber.trim())
                put("rol", "Cliente")
            }
        }
        SessionManager.exitGuestMode()
    }

    suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        auth.signInWith(Email) {
            this.email = email.trim()
            this.password = password.trim()
        }
        SessionManager.exitGuestMode()
    }

    suspend fun signInWithGoogleIdToken(idToken: String): Result<Unit> = runCatching {
        auth.signInWith(IDToken) {
            this.idToken = idToken
            provider = Google
        }
        SessionManager.exitGuestMode()
    }

    suspend fun getCurrentUserProfile(): Result<User?> = runCatching {
        val currentUserId = auth.currentUserOrNull()?.id ?: return@runCatching null
        profilesTable
            .select {
                filter {
                    eq("id", currentUserId)
                }
            }
            .decodeSingleOrNull<User>()
    }

    suspend fun logout(): Result<Unit> = runCatching {
        auth.signOut()
    }
}