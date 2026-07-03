package com.example.lintaskota;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RiwayatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        RecyclerView rvRiwayat = findViewById(R.id.rvRiwayat);
        TextView tvEmptyState = findViewById(R.id.tvEmptyState);

        List<Tiket> listTiket = new ArrayList<>();
        listTiket.add(new Tiket("Makassar -> Palopo", "25 Mei 2024", "08:00", "Selesai"));
        listTiket.add(new Tiket("Makassar -> Parepare", "10 April 2024", "10:00", "Selesai"));

        if (listTiket.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
        } else {
            RiwayatAdapter adapter = new RiwayatAdapter(listTiket);
            rvRiwayat.setLayoutManager(new LinearLayoutManager(this));
            rvRiwayat.setAdapter(adapter);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}