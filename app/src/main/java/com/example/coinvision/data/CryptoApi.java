package com.example.coinvision.data;

import com.example.coinvision.model.CoinModel;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface CryptoApi {


    @GET("coins/markets")
    Call<List<CoinModel>> getCoins(
            @Query("vs_currency") String currency,  // usd
            @Query("order") String order,           // market_cap_desc
            @Query("per_page") int perPage,         // 10 or 20 items
            @Query("page") int page,                // page number
            @Query("sparkline") boolean sparkline   // false
    );
}