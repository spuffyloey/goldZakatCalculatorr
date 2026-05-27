package com.example.individualassignment;

import android.content.Intent;
import android.graphics.Paint; // Make sure to add this import!
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvGithubLink = findViewById(R.id.tvGithubLink);

        tvGithubLink.setPaintFlags(tvGithubLink.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

        tvGithubLink.setOnClickListener(v -> {
            String url = tvGithubLink.getText().toString();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}