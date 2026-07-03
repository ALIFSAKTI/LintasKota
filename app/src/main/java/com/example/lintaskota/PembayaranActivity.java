package com.example.lintaskota;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.text.NumberFormat;
import java.util.Locale;

public class PembayaranActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pembayaran);

        TextView tvTotalBayar = findViewById(R.id.tvTotalBayar);
        MaterialButton btnKonfirmasiBayar = findViewById(R.id.btnKonfirmasiBayar);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        Intent intent = getIntent();
        String rute = intent.getStringExtra("RUTE");
        String tanggal = intent.getStringExtra("TANGGAL");
        String travel = intent.getStringExtra("TRAVEL");
        String layanan = intent.getStringExtra("LAYANAN");
        String posisi = intent.getStringExtra("POSISI");
        String tambahan = intent.getStringExtra("TAMBAHAN");
        String hargaStr = intent.getStringExtra("HARGA");

        int total = 0;
        if (hargaStr != null) {
            total = Integer.parseInt(hargaStr.replaceAll("[^0-9]", ""));
        }

        if (tambahan != null) {
            if (tambahan.contains("Bagasi")) total += 50000;
            if (tambahan.contains("Asuransi")) total += 10000;
        }

        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        tvTotalBayar.setText(formatRupiah.format(total));

        btnKonfirmasiBayar.setOnClickListener(v -> {
            Intent intentKonfirmasi = new Intent(PembayaranActivity.this, KonfirmasiActivity.class);
            intentKonfirmasi.putExtra("RUTE", rute);
            intentKonfirmasi.putExtra("TANGGAL", tanggal);
            intentKonfirmasi.putExtra("TRAVEL", travel);
            intentKonfirmasi.putExtra("LAYANAN", layanan);
            intentKonfirmasi.putExtra("POSISI", posisi);
            intentKonfirmasi.putExtra("TAMBAHAN", tambahan);
            startActivity(intentKonfirmasi);
        });
    }
}