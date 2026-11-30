package com.example.coinvision;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView; // 👉 កុំភ្លេច Import អាហ្នឹង
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // ១. ចាប់យកប៊ូតុង Back ពី XML (ត្រូវប្រាកដថា ID ក្នុង XML គឺ btnBack)
        ImageView btnBack = findViewById(R.id.btnBack);

        // ២. ដាក់ Event ពេលចុច -> ឱ្យបិទផ្ទាំងនេះ (ស្មើនឹងថយក្រោយ)
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // 👉 ពាក្យបញ្ជា finish() គឺសម្រាប់បិទផ្ទាំងនេះចោល រួចត្រឡប់ទៅក្រោយ
            }
        });
    }
}