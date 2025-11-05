package com.example.lab04;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ImageView img = findViewById(R.id.imgDetail);
        TextView name = findViewById(R.id.txtNameDetail);
        TextView price = findViewById(R.id.txtPriceDetail);

        img.setImageResource(getIntent().getIntExtra("image", 0));
        name.setText(getIntent().getStringExtra("name"));
        price.setText(getIntent().getStringExtra("price"));
    }
}
