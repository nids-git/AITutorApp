package com.example.aitutorapp.di

import android.util.Log
import com.example.aitutorapp.BuildConfig
import com.example.aitutorapp.data.remote.AuthApi
import com.example.aitutorapp.data.remote.ConversationApi
import com.example.aitutorapp.data.remote.ProfileApi
import com.example.aitutorapp.data.remote.UnauthorizedSessionHandler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.google.firebase.auth.FirebaseAuth
import okhttp3.OkHttpClient
import okhttp3.Interceptor
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideOkHttpClient(unauthorizedSessionHandler: UnauthorizedSessionHandler): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor { message ->
            Log.d("ApiNetwork", message)
        }.apply {
            // Keep request bodies out of logs because auth requests contain identity tokens.
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(Interceptor { chain ->
                val response = chain.proceed(chain.request())
                if (response.code == 401 && chain.request().header("Authorization") != null) {
                    unauthorizedSessionHandler.onUnauthorized()
                }
                val body = response.body ?: return@Interceptor response
                val responseText = body.string()

                Log.d("ApiResponse", " ApiResponse: $responseText")
                response.newBuilder()
                    .body(okhttp3.ResponseBody.create(body.contentType(), responseText))
                    .build()
            })
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.API_BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi = retrofit.create(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideProfileApi(retrofit: Retrofit): ProfileApi = retrofit.create(ProfileApi::class.java)

    @Provides
    @Singleton
    fun provideConversationApi(retrofit: Retrofit): ConversationApi = retrofit.create(ConversationApi::class.java)
}
