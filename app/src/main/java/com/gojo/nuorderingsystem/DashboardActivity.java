package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    private String username;
    private CheckBox cbBurger, cbFries, cbIcedTea;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvUsername = findViewById(R.id.tvUsername);
        cbBurger = findViewById(R.id.cbBurger);
        cbFries = findViewById(R.id.cbFries);
        cbIcedTea = findViewById(R.id.cbIcedTea);
        Button btnShare = findViewById(R.id.btnShare);

        username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        tvUsername.setText("Welcome, " + username + "!");

        btnShare.setOnClickListener(v -> shareOrder());
    }

    private void shareOrder() {
        StringBuilder order = new StringBuilder();
        int total = 0;

        if (cbBurger.isChecked()) {
            order.append("- Burger (₱65)\n");
            total += 65;
        }
        if (cbFries.isChecked()) {
            order.append("- Fries (₱45)\n");
            total += 45;
        }
        if (cbIcedTea.isChecked()) {
            order.append("- Iced Tea (₱35)\n");
            total += 35;
        }

        if (order.length() == 0) {
            Toast.makeText(this, "Please select at least one item.", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "Order of " + username + ":\n" + order + "Total: ₱" + total;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);
        startActivity(Intent.createChooser(shareIntent, "Share Order"));
    }
}