package com.example.jelajahku.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SessionTokenStore {
    @Volatile var accessToken: String? = null
}

private class BearerTokenInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): okhttp3.Response {
        val request = chain.request().newBuilder().apply {
            SessionTokenStore.accessToken?.takeIf { it.isNotBlank() }?.let { token -> addHeader("Authorization", "Bearer $token") }
        }.build()
        android.util.Log.d("JelajahKuNet", "-> ${request.method} ${request.url}")
        return try {
            val response = chain.proceed(request)
            android.util.Log.d("JelajahKuNet", "<- ${response.code} ${request.url}")
            response
        } catch (error: Exception) {
            android.util.Log.e("JelajahKuNet", "!! ${error.javaClass.simpleName}: ${error.message} (${request.url})")
            throw error
        }
    }
}

object RetrofitClient {
    /** 10.0.2.2 adalah alias localhost host dari Android emulator. */
    const val BASE_URL = "http://10.0.2.2:3000/"
    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(BearerTokenInterceptor())
        // Hash bcrypt di backend bisa butuh beberapa detik, jadi timeout dibuat longgar.
        .connectTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .build()
    val backend: BackendApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BackendApi::class.java)
    }

    /** Klien tanpa header Authorization, dipakai untuk meminta accessToken baru. */
    private val refreshClient = OkHttpClient.Builder()
        .connectTimeout(20, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(40, java.util.concurrent.TimeUnit.SECONDS)
        .build()

    val publicApi: BackendApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(refreshClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BackendApi::class.java)
    }
}
