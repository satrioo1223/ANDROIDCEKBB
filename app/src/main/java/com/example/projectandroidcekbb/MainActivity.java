package com.example.projectandroidcekbb;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etBB, etTB;
    Button btnCek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etBB = findViewById(R.id.etBB);
        etTB = findViewById(R.id.etTB);
        btnCek = findViewById(R.id.btnCek);

        btnCek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama = etNama.getText().toString().trim();
                String bbStr = etBB.getText().toString().trim();
                String tbStr = etTB.getText().toString().trim();


                if (nama.isEmpty() || bbStr.isEmpty() || tbStr.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Semua data wajib diisi!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                double bb = Double.parseDouble(bbStr);
                double tb = Double.parseDouble(tbStr);

                Intent intent = new Intent(MainActivity.this, maindua.class);
                intent.putExtra("nama", nama);
                intent.putExtra("bb", bb);
                intent.putExtra("tb", tb);
                startActivity(intent);
            }
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        etNama.setText("");
        etBB.setText("");
        etTB.setText("");
    }
}
