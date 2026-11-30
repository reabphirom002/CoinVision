package com.example.coinvision.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "portfolio_table") // ឈ្មោះតារាងក្នុង DB
public class PortfolioEntity {

    @PrimaryKey(autoGenerate = true)
    public int id; // លេខរៀង (1, 2, 3...)

    public String name;
    public String symbol;
    public double price;
    public String image;

    // Constructor
    public PortfolioEntity(String name, String symbol, double price, String image) {
        this.name = name;
        this.symbol = symbol;
        this.price = price;
        this.image = image;
    }
}