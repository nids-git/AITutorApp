package com.example.aitutorapp.feature.auth.presentation

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.example.aitutorapp.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

internal suspend fun requestGoogleIdToken(context: Context): String {
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(false)
        .setServerClientId(context.getString(R.string.default_web_client_id))
        .setAutoSelectEnabled(false)
        .build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()
    val response = CredentialManager.create(context).getCredential(context, request)
    val credential = response.credential
    if (credential is CustomCredential &&
        credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
    ) {
        val idToken = GoogleIdTokenCredential.createFrom(credential.data).idToken
        // ID tokens are bearer credentials. Log only that one was received and its length.
        Log.d("GoogleCredentialSignIn", "Google ID token received; =${idToken}")
        Log.d("GoogleCredentialSignIn", "Google ID token received; length=${idToken.length}")
        return idToken
    }
    error("Google did not return a supported sign-in credential.")
}
