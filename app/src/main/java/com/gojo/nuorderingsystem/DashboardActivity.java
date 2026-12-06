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
    private CheckBox cbBurger, cbPizza, cbFries, cbSpaghetti;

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
        cbPizza = findViewById(R.id.cbPizza);
        cbFries = findViewById(R.id.cbFries);
        cbSpaghetti = findViewById(R.id.cbSpaghetti);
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

        if (cbBurger.isChecked()) order.append("- Burger\n");
        if (cbPizza.isChecked()) order.append("- Pizza\n");
        if (cbFries.isChecked()) order.append("- Fries\n");
        if (cbSpaghetti.isChecked()) order.append("- Spaghetti\n");

        if (order.length() == 0) {
            Toast.makeText(this, "Please select at least one item.", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "Order of " + username + ":\n" + order;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, message);
        startActivity(Intent.createChooser(shareIntent, "Share order via"));
    }
}