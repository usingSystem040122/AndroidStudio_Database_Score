package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper myDb;
    EditText txt_Name,txt_LastName,txt_Score;
    Button btn_apply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        myDb = new DatabaseHelper(this);

        txt_Name = findViewById(R.id.txt_Name);
        txt_LastName = findViewById(R.id.txt_LastName);
        txt_Score = findViewById(R.id.txt_Score);
        btn_apply = findViewById(R.id.btn_apply);
        addData();

    }

    public void addData(){
        btn_apply.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        boolean isInserted = myDb.insertData(txt_Name.getText().toString(),
                                txt_LastName.getText().toString(),
                                txt_Score.getText().toString());

                        if(isInserted == true){
                            Toast.makeText(MainActivity.this, "DATA INSERTED", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(MainActivity.this, "NOT INSERTED", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );
    }
}