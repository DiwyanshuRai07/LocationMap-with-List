package com.mvlchain.di.network

import com.mvlchain.data.api.AirQualityApi
import com.mvlchain.data.api.LocationApi
import com.mvlchain.di.AirQualityRetrofit
import com.mvlchain.di.LocationRetrofit
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient {

        return OkHttpClient.Builder().addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }).build()
    }

    @AirQualityRetrofit
    @Provides
    @Singleton
    fun provideAirRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit {

        return Retrofit.Builder().baseUrl("https://api.waqi.info/").client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    @LocationRetrofit
    @Provides
    @Singleton
    fun provideLocationRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit {

        return Retrofit.Builder().baseUrl("https://api.bigdatacloud.net/").client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    @Provides
    @Singleton
    fun provideAirApi(
        @AirQualityRetrofit retrofit: Retrofit
    ): AirQualityApi {

        return retrofit.create(AirQualityApi::class.java)
    }

    @Provides
    @Singleton
    fun provideLocationApi(
        @LocationRetrofit retrofit: Retrofit
    ): LocationApi {

        return retrofit.create(LocationApi::class.java)
    }
}