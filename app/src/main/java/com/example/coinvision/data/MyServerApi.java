package com.example.coinvision.data;

import com.example.coinvision.model.ApiResponse;
import com.example.coinvision.model.PortfolioEntity;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface MyServerApi {

    // 1. Register
    @FormUrlEncoded
    @POST("register.php")
    Call<ApiResponse> register(
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );

    // 2. Login
    @FormUrlEncoded
    @POST("login.php")
    Call<ApiResponse> login(
            @Field("email") String email,
            @Field("password") String password
    );

    // 3. Add Coin to Portfolio
    @FormUrlEncoded
    @POST("add_coin.php")
    Call<ApiResponse> addCoin(
            @Field("user_email") String userEmail,
            @Field("name") String name,
            @Field("symbol") String symbol,
            @Field("price") double price,
            @Field("image") String image
    );

    // 4. Get Portfolio List (តាម Email អ្នក Login)
    @FormUrlEncoded
    @POST("get_portfolio.php")
    Call<List<PortfolioEntity>> getPortfolio(
            @Field("email") String email
    );

    // 5. Delete Coin
    @FormUrlEncoded
    @POST("delete_coin.php")
    Call<ApiResponse> deleteCoin(
            @Field("id") int id
    );
}