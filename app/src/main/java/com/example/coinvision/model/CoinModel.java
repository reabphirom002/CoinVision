package com.example.coinvision.model;

import com.google.gson.annotations.SerializedName;

public class CoinModel {
    // ឈ្មោះ variable ត្រូវដូចគ្នាជាមួយ JSON របស់ API
    private String id;
    private String symbol;
    private String name;
    private String image;

    @SerializedName("current_price") // ឈ្មោះក្នុង JSON គឺ current_price
    private double currentPrice;

    @SerializedName("price_change_percentage_24h") // ឈ្មោះក្នុង JSON វែងពេក
    private double priceChangePercentage24h;

    // Constructor, Getters (ចុច Alt+Insert ឬ Copy ខាងក្រោម)
    public String getName() { return name; }
    public String getSymbol() { return symbol; }
    public String getImage() { return image; }
    public double getCurrentPrice() { return currentPrice; }
    public double getPriceChangePercentage24h() { return priceChangePercentage24h; }

}