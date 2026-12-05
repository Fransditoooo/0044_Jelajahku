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
        return chain.proceed(request)
    }
}

object RetrofitClient {
    const val BASE_URL = "http://10.0.2.2:3000/"
    private val httpClient = OkHttpClient.Builder().addInterceptor(BearerTokenInterceptor()).build()
    val backend: BackendApi by lazy { Retrofit.Builder().baseUrl(BASE_URL).client(httpClient).addConverterFactory(GsonConverterFactory.create()).build().create(BackendApi::class.java) }
    val api: ApiService = DemoApiService()
}

fun apiService(): ApiService = RetrofitClient.api
