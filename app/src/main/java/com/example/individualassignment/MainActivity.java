package com.example.individualassignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etPrice;
    private RadioGroup rgType;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    private final String GITHUB_URL = "https://github.com/spuffyloey/goldZakatCalculator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Binding layout elements
        etWeight = findViewById(R.id.etWeight);
        etPrice = findViewById(R.id.etPrice);
        rgType = findViewById(R.id.rgType);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnClear = findViewById(R.id.btnClear);

        btnCalculate.setOnClickListener(v -> calculateZakat());
        btnClear.setOnClickListener(v -> clearForm());
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        int selectedRadioId = rgType.getCheckedRadioButtonId();

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter the gold weight!");
            etWeight.requestFocus();
            return;
        }

        if (priceStr.isEmpty()) {
            etPrice.setError("Please enter the current gold price!");
            etPrice.requestFocus();
            return;
        }

        if (selectedRadioId == -1) {
            Toast.makeText(this, "Please select type of gold", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            // Parsing valid numeric inputs safely
            double weight = Double.parseDouble(weightStr);
            double currentPrice = Double.parseDouble(priceStr);

            // Determine Uruf (Threshold X) based on criteria
            double X = 0.0;
            if (selectedRadioId == R.id.rbKeep) {
                X = 85.0;
            } else if (selectedRadioId == R.id.rbWear) {
                X = 200.0;
            }

            // Calculation Logic
            double totalValue = weight * currentPrice;
            double weightDifference = weight - X;
            double zakatPayableValue = 0.0;

            if (weightDifference > 0) {
                zakatPayableValue = weightDifference * currentPrice;
            }

            double totalZakat = zakatPayableValue * 0.025;

            // Output data formatted precisely to two decimal points
            tvTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalValue));
            tvPayableValue.setText(String.format("Zakat Payable Value: RM %.2f", zakatPayableValue));
            tvTotalZakat.setText(String.format("Total Zakat: RM %.2f", totalZakat));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid numeric format entered.", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        etWeight.setText("");
        etPrice.setText("");
        rgType.clearCheck(); // Clears both Radio Buttons

        // Reset output values to default layout indicators
        tvTotalValue.setText("RM 0.00");
        tvPayableValue.setText("RM 0.00");
        tvTotalZakat.setText("RM 0.00");

        etWeight.setError(null);
        etPrice.setError(null);

        etWeight.requestFocus();

        Toast.makeText(this, "Form reset completed", Toast.LENGTH_SHORT).show();
    }

    // --- Action Bar Menu Handling ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Calculate your gold zakat with my application. Source Code: " + GITHUB_URL);
            startActivity(Intent.createChooser(shareIntent, "Share app link via"));
            return true;
        } else if (id == R.id.action_about) {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}