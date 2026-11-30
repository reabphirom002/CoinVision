package com.example.coinvision.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.coinvision.model.PortfolioEntity;

import java.util.List;

@Dao
public interface PortfolioDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCoin(PortfolioEntity coin);


    @Query("SELECT * FROM portfolio_table ORDER BY id DESC")
    List<PortfolioEntity> getAllCoins();


    @Delete
    void deleteCoin(PortfolioEntity coin);
}