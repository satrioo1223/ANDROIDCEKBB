package com.example.projectandroidcekbb;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class maindua extends AppCompatActivity {

    TextView tvNama, tvStatusBB, tvStatusObesitas;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.xmldua);

        tvNama = findViewById(R.id.tvNama);
        tvStatusBB = findViewById(R.id.tvStatusBB);
        tvStatusObesitas = findViewById(R.id.tvStatusObesitas);
        btnBack = findViewById(R.id.btnBack);

        String nama = getIntent().getStringExtra("nama");
        double bb = getIntent().getDoubleExtra("bb", 0);
        double tbCm = getIntent().getDoubleExtra("tb", 0);

        double tbM = tbCm / 100;
        double bmi = bb / (tbM * tbM);

        String statusBB;
        if (bmi >= 18.5 && bmi <= 24.9) {
            statusBB = "Berat Badan: BB IDEAL";
        } else {
            statusBB = "Berat Badan: KURANG IDEAL";
        }

        String statusObesitas;
        if (bmi >= 30) {
            statusObesitas = "Status: OBESITAS";
        } else {
            statusObesitas = "Status: TIDAK OBESITAS";
        }

        tvNama.setText("Nama: " + nama);
        tvStatusBB.setText(statusBB);
        tvStatusObesitas.setText(statusObesitas);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
