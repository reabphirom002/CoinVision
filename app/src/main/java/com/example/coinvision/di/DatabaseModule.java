package com.example.coinvision.di;

import android.content.Context;
import androidx.room.Room;

import com.example.coinvision.data.AppDatabase;
import com.example.coinvision.data.PortfolioDao;
import com.example.coinvision.data.UserDao; // 👉 Import UserDao ផង

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {

    // 1. បង្កើត Database ធំ
    @Provides
    @Singleton
    public static AppDatabase provideDatabase(@ApplicationContext Context context) {
        return Room.databaseBuilder(context, AppDatabase.class, "coin_vision_db")
                .fallbackToDestructiveMigration() // លុប Table ចាស់ចោលបើមានការកែប្រែ (សំខាន់ណាស់ពេលនេះ)
                .allowMainThreadQueries() // អនុញ្ញាតឱ្យ Run លើ Main Thread
                .build();
    }

    // 2. ផ្តល់ PortfolioDao ទៅឱ្យ Hilt (នេះជាកន្លែងដែលប្អូនខ្វះ)
    @Provides
    @Singleton
    public static PortfolioDao providePortfolioDao(AppDatabase database) {
        return database.portfolioDao();
    }

    // 3. ផ្តល់ UserDao ទៅឱ្យ Hilt (សម្រាប់ Login/Register)
    @Provides
    @Singleton
    public static UserDao provideUserDao(AppDatabase database) {
        return database.userDao();
    }
}