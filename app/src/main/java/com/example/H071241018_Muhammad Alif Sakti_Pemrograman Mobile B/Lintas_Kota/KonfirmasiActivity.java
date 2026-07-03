package com.example.lintaskota;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class KonfirmasiActivity extends AppCompatActivity {

    private String dataStruk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konfirmasi);

        TextView tvStruk = findViewById(R.id.tvStruk);
        MaterialButton btnSimpan = findViewById(R.id.btnSimpanTiket);
        MaterialButton btnKeRiwayat = findViewById(R.id.btnKeRiwayat);
        ImageView ivLogoHome = findViewById(R.id.ivLogoHome);

        ivLogoHome.setOnClickListener(v -> {
            Intent intentHome = new Intent(KonfirmasiActivity.this, MainActivity.class);
            intentHome.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intentHome);
            finish();
        });

        Intent intent = getIntent();
        String rute = intent.getStringExtra("RUTE");
        String tanggal = intent.getStringExtra("TANGGAL");
        String travel = intent.getStringExtra("TRAVEL");
        String layanan = intent.getStringExtra("LAYANAN");
        String posisi = intent.getStringExtra("POSISI");
        String tambahan = intent.getStringExtra("TAMBAHAN");

        dataStruk = String.format(Locale.getDefault(),
                "===== E-TIKET LINTASKOTA =====\n" +
                "Waktu Pesan: %s\n" +
                "------------------------------\n" +
                "Travel   : %s\n" +
                "Rute     : %s\n" +
                "Tanggal  : %s\n" +
                "Layanan  : %s\n" +
                "Kursi    : %s\n" +
                "Tambahan : %s\n" +
                "------------------------------\n" +
                "STATUS   : LUNAS / PAID\n" +
                "==============================",
                getTimestamp(), travel, rute, tanggal, layanan, posisi, tambahan);

        tvStruk.setText(dataStruk);

        btnSimpan.setOnClickListener(v -> {
            String namaFile = "Tiket_" + System.currentTimeMillis() + ".txt";
            simpanKeFile(namaFile, dataStruk);
        });

        btnKeRiwayat.setOnClickListener(v -> {
            Intent intentRiwayat = new Intent(KonfirmasiActivity.this, RiwayatActivity.class);
            startActivity(intentRiwayat);
        });
    }

    private void simpanKeFile(String namaFile, String isi) {
        try (FileOutputStream fos = openFileOutput(namaFile, Context.MODE_PRIVATE)) {
            fos.write(isi.getBytes(StandardCharsets.UTF_8));
            Toast.makeText(this, "E-Tiket tersimpan: " + namaFile, Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "Gagal menyimpan file!", Toast.LENGTH_SHORT).show();
        }
    }

    private String getTimestamp() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
    }
}
