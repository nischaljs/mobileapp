package com.example.sqllitedatabase;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        EditText editName, editPhone;

        TextView txt_result;

        Button btnInsert, btnSearch;

        super.onCreate(savedInstanceState);

        setContentView(R.layout.my_activity_layout);


        editName =findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);


        btnInsert =findViewById(R.id.btnInsert);
        btnSearch =findViewById(R.id.btnSearch);

        btnInsert.setOnClickListener( e->{});
    }
}
