package com.example.bmicalculate;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText etAge, etWeight, etHeightFeet, etHeightInch;
    private Button btnCalculate;
    private TextView tvBmiResult, tvBmiStatus, tvWeightRange;
    private TextView tvGenderMale, tvGenderFemale;
    private String selectedGender = "Male"; // Default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Views initialize
        etAge = findViewById(R.id.et_age);
        etWeight = findViewById(R.id.et_weight);
        etHeightFeet = findViewById(R.id.et_height_feet);
        etHeightInch = findViewById(R.id.et_height_inch);
        btnCalculate = findViewById(R.id.btn_calculate_bmi);
        tvBmiResult = findViewById(R.id.tv_bmi_result);
        tvBmiStatus = findViewById(R.id.tv_bmi_status);
        tvWeightRange = findViewById(R.id.tv_weight_range);
        tvGenderMale = findViewById(R.id.tv_gender_male);
        tvGenderFemale = findViewById(R.id.tv_gender_female);

        updateWeightRange(66.0f);

        tvGenderMale.setOnClickListener(v -> {
            selectedGender = "Male";
            tvGenderMale.setBackgroundResource(R.drawable.selected_gender_background);
            tvGenderFemale.setBackground(null);
        });

        tvGenderFemale.setOnClickListener(v -> {
            selectedGender = "Female";
            tvGenderFemale.setBackgroundResource(R.drawable.selected_gender_background);
            tvGenderMale.setBackground(null);
        });

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBmi();
            }
        });
    }

    private void calculateBmi() {
        String weightStr = etWeight.getText().toString();
        String feetStr = etHeightFeet.getText().toString();
        String inchStr = etHeightInch.getText().toString();
        String ageStr = etAge.getText().toString();

        if (weightStr.isEmpty() || feetStr.isEmpty() || inchStr.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, "অনুগ্রহ করে সব তথ্য পূরণ করুন।", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            float weightKg = Float.parseFloat(weightStr);
            float feet = Float.parseFloat(feetStr);
            float inch = Float.parseFloat(inchStr);
            float totalInches = (feet * 12) + inch;
            float heightMeters = totalInches * 0.0254f;

            if (heightMeters <= 0) {
                Toast.makeText(this, "উচ্চতা অবশ্যই ০ এর চেয়ে বেশি হতে হবে।", Toast.LENGTH_SHORT).show();
                return;
            }

            float bmi = weightKg / (heightMeters * heightMeters);
            DecimalFormat df = new DecimalFormat("0.0");
            tvBmiResult.setText(df.format(bmi));
            displayBmiResult(bmi);
            updateWeightRange(totalInches);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "অনুগ্রহ করে বৈধ সংখ্যা দিন।", Toast.LENGTH_SHORT).show();
        }
    }

    private void displayBmiResult(float bmi) {
        String status;
        int color;

        if (bmi < 18.5) {
            status = "Underweight";
            color = getColor(R.color.status_underweight);
        } else if (bmi >= 18.5 && bmi < 24.9) {
            status = "Normal";
            color = getColor(R.color.status_normal);
        } else if (bmi >= 24.9 && bmi < 29.9) {
            status = "Overweight";
            color = getColor(R.color.status_overweight);
        } else {
            status = "Obese";
            color = getColor(R.color.status_obese);
        }

        tvBmiStatus.setText(status);
        // টেক্সট কালার সাদা করে দিচ্ছি যাতে সার্কেলের ভেতরে পরিষ্কার দেখা যায়
        tvBmiResult.setTextColor(getColor(R.color.white));
        tvBmiResult.getBackground().setTint(color);
    }

    private void updateWeightRange(float totalInches) {
        float heightMeters = totalInches * 0.0254f;
        float minWeight = 18.5f * (heightMeters * heightMeters);
        float maxWeight = 24.9f * (heightMeters * heightMeters);
        DecimalFormat df = new DecimalFormat("0.0");
        String range = df.format(minWeight) + " - " + df.format(maxWeight) + " kg";
        tvWeightRange.setText(range);
    }
}
