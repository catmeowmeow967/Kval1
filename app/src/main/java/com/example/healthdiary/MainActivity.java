package com.example.healthdiary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_ADD_RECORD = 1;
    private RecyclerView rvRecords;
    private RecordAdapter adapter;
    private List<Record> recordList;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvRecords = findViewById(R.id.rvRecords);
        FloatingActionButton fabAddRecord = findViewById(R.id.fabAddRecord);
        ImageView ivLogout = findViewById(R.id.ivLogout);
        tvEmpty = findViewById(R.id.tvEmpty);

        recordList = new ArrayList<>();


        recordList.add(new Record("25.06.2026", "118", "78", "70", "5.0", "Хорошо", "После утренней прогулки"));
        recordList.add(new Record("24.06.2026", "125", "82", "75", "5.4", "Нормально", ""));

        adapter = new RecordAdapter(recordList);
        rvRecords.setLayoutManager(new LinearLayoutManager(this));
        rvRecords.setAdapter(adapter);

        checkEmpty();

        fabAddRecord.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddRecordActivity.class);
                startActivityForResult(intent, REQUEST_ADD_RECORD);
            }
        });

        ivLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_ADD_RECORD && resultCode == RESULT_OK && data != null) {
            String systolic = data.getStringExtra("systolic");
            String diastolic = data.getStringExtra("diastolic");
            String pulse = data.getStringExtra("pulse");
            String sugar = data.getStringExtra("sugar");
            String feeling = data.getStringExtra("feeling");
            String note = data.getStringExtra("note");

            String currentDate = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date());
            Record record = new Record(currentDate, systolic, diastolic, pulse, sugar, feeling, note);
            adapter.addRecord(record);
            checkEmpty();
        }
    }

    private void checkEmpty() {
        if (recordList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rvRecords.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rvRecords.setVisibility(View.VISIBLE);
        }
    }
}