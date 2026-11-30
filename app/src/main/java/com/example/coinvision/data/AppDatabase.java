package com.example.coinvision.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.example.coinvision.model.PortfolioEntity;
import com.example.coinvision.model.UserEntity; // 👉 Import ថ្មី


@Database(entities = {PortfolioEntity.class, UserEntity.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract PortfolioDao portfolioDao();
    public abstract UserDao userDao();
}