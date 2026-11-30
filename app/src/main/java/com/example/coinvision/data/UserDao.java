package com.example.coinvision.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.coinvision.model.UserEntity;

@Dao
public interface UserDao {
    // ចុះឈ្មោះ (Save User)
    @Insert
    void registerUser(UserEntity user);

    // Login (រកមើលថាមាន Email និង Password ហ្នឹងអត់?)
    @Query("SELECT * FROM user_table WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    // ឆែកមើលថា Email នេះមានគេប្រើនៅ?
    @Query("SELECT * FROM user_table WHERE email = :email LIMIT 1")
    UserEntity checkEmail(String email);


    @Query("DELETE FROM user_table WHERE email = :email")
    void deleteUserByEmail(String email);


    // 👉 បន្ថែមថ្មី៖ សម្រាប់ប្ដូរលេខសម្ងាត់
        @Query("UPDATE user_table SET password = :newPassword WHERE email = :email")
        void updatePassword(String email, String newPassword);
    }