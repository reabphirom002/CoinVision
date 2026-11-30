package com.example.coinvision.di;

import com.example.coinvision.data.CryptoApi;
import javax.inject.Singleton;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class) // ដាក់ឱ្យប្រើបានពេញមួយ App
public class NetworkModule {

    // Base URL របស់ CoinGecko
    private static final String BASE_URL = "https://api.coingecko.com/api/v3/";

    @Provides
    @Singleton
    public static Retrofit provideRetrofit() {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Provides
    @Singleton
    public static CryptoApi provideCryptoApi(Retrofit retrofit) {
        return retrofit.create(CryptoApi.class);
    }
}