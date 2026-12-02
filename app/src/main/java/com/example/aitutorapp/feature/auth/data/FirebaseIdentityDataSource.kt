package com.example.aitutorapp.feature.auth.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import javax.inject.Inject
import kotlinx.coroutines.tasks.await

class FirebaseIdentityDataSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) {
    suspend fun signInWithGoogleIdToken(googleIdToken: String): String {
        val credential = GoogleAuthProvider.getCredential(googleIdToken, null)
        firebaseAuth.signInWithCredential(credential).await()
        return firebaseAuth.currentUser?.getIdToken(true)?.await()?.token
            ?: error("Firebase did not return an ID token.")
    }

    suspend fun continueAsGuest(): String {
        firebaseAuth.signInAnonymously().await()
        return firebaseAuth.currentUser?.getIdToken(true)?.await()?.token
            ?: error("Firebase did not return an ID token.")
    }

    fun signOut() {
        firebaseAuth.signOut()
    }
}
