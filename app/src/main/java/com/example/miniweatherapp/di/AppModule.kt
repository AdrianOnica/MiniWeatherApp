package com.example.miniweatherapp.di

import com.example.miniweatherapp.data.WeatherApiService
import com.example.miniweatherapp.domain.WeatherApiRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org")
            .client(OkHttpClient.Builder().addInterceptor { chain ->
                val newUrl = chain.request().url.newBuilder()
                    .addQueryParameter("appid", "90da0d43cd9acf0edc16600fc405b186").build()
                val request = chain.request().newBuilder().url(newUrl).build()
                chain.proceed(request)
            }
                .build())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(retrofit: Retrofit) = retrofit.create(WeatherApiService::class.java)

    @Provides
    @Singleton
    fun provideRepository(api: WeatherApiService): WeatherApiRepositoryImpl {
        return WeatherApiRepositoryImpl(api)
    }
}
