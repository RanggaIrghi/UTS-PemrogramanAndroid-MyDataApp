package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {
    private EditText inptNim, inptNama, inptProdi, inptKelas, inptAlamat, inptEmail;
    private Button btnTambah, btnLogout;
    private ListView lstData;

    private ArrayList<String> dataList;
    private ArrayAdapter<String> adapter;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        inptNim = findViewById(R.id.inptNim);
        inptNama = findViewById(R.id.inptNama);
        inptProdi = findViewById(R.id.inptProdi);
        inptKelas = findViewById(R.id.inptKelas);
        inptAlamat = findViewById(R.id.inptAlamat);
        inptEmail = findViewById(R.id.inptEmail);
        btnTambah = findViewById(R.id.btnTambah);
        btnLogout = findViewById(R.id.btnLogout);
        lstData = findViewById(R.id.lstData);

        dataList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        lstData.setAdapter(adapter);

        sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nim = inptNim.getText().toString().trim();
                String nama = inptNama.getText().toString().trim();
                String prodi = inptProdi.getText().toString().trim();
                String kelas = inptKelas.getText().toString().trim();
                String alamat = inptAlamat.getText().toString().trim();
                String email = inptEmail.getText().toString().trim();

                if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() || kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                    Toast.makeText(DashboardActivity.this, "Semua data form wajib diisi!", Toast.LENGTH_SHORT).show();
                } else {
                    String infoMahasiswa = "NIM: " + nim + "\n" +
                            "Nama: " + nama + "\n" +
                            "Prodi: " + prodi + " (" + kelas + ")\n" +
                            "Alamat: " + alamat + "\n" +
                            "Email: " + email;

                    dataList.add(infoMahasiswa);
                    adapter.notifyDataSetChanged();
                    bersihkanForm();
                    Toast.makeText(DashboardActivity.this, "Data Berhasil Ditambahkan", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                Toast.makeText(DashboardActivity.this, "Berhasil Logout", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void  bersihkanForm() {
        inptNim.setText("");
        inptNama.setText("");
        inptProdi.setText("");
        inptKelas.setText("");
        inptAlamat.setText("");
        inptEmail.setText("");
    }
}