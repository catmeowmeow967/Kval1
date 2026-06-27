package com.example.healthdiary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class AddRecordActivity extends AppCompatActivity {

    private TextInputEditText etSystolic, etDiastolic, etPulse, etSugar, etNote;
    private Spinner spinnerFeeling;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_record);

        etSystolic = findViewById(R.id.etSystolic);
        etDiastolic = findViewById(R.id.etDiastolic);
        etPulse = findViewById(R.id.etPulse);
        etSugar = findViewById(R.id.etSugar);
        etNote = findViewById(R.id.etNote);
        spinnerFeeling = findViewById(R.id.spinnerFeeling);
        btnSave = findViewById(R.id.btnSave);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Отлично", "Хорошо", "Нормально", "Плохо", "Очень плохо"}
        );
        spinnerFeeling.setAdapter(adapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("systolic", etSystolic.getText().toString());
                resultIntent.putExtra("diastolic", etDiastolic.getText().toString());
                resultIntent.putExtra("pulse", etPulse.getText().toString());
                resultIntent.putExtra("sugar", etSugar.getText().toString());
                resultIntent.putExtra("feeling", spinnerFeeling.getSelectedItem().toString());
                resultIntent.putExtra("note", etNote.getText().toString());
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}