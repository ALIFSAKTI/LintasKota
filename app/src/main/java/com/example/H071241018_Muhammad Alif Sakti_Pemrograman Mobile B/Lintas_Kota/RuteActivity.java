package com.example.lintaskota;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class RuteActivity extends AppCompatActivity {

    private final String[] namaSopir = {
            "Budi - Toyota Hiace Premio",
            "Ahmad - Kijang Innova Reborn",
            "Daeng Amir - Toyota Avanza",
            "Hendra - Isuzu Elf"
    };

    private final String[] hargaTiket = {
            "Rp 180.000",
            "Rp 200.000",
            "Rp 150.000",
            "Rp 170.000"
    };

    private final String[] ratingSopir = {
            "⭐ 4.9 (120 Ulasan)",
            "⭐ 4.8 (85 Ulasan)",
            "⭐ 4.6 (40 Ulasan)",
            "⭐ 4.7 (95 Ulasan)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rute);

        TextView tvHeaderRoute = findViewById(R.id.tvHeaderRoute);
        TextView tvHeaderDate = findViewById(R.id.tvHeaderDate);
        ListView lvRute = findViewById(R.id.lvRute);

        Intent intent = getIntent();
        String asal = intent.getStringExtra("ASAL");
        String tujuan = intent.getStringExtra("TUJUAN");
        String tanggal = intent.getStringExtra("TANGGAL");

        tvHeaderRoute.setText(getString(R.string.rute_format, asal, tujuan));
        tvHeaderDate.setText(tanggal);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RuteAdapter adapter = new RuteAdapter(this, namaSopir, hargaTiket, ratingSopir);
        lvRute.setAdapter(adapter);

        lvRute.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentBooking = new Intent(RuteActivity.this, BookingActivity.class);
            intentBooking.putExtra("ASAL", asal);
            intentBooking.putExtra("TUJUAN", tujuan);
            intentBooking.putExtra("TANGGAL", tanggal);
            intentBooking.putExtra("NAMA_TRAVEL", namaSopir[position]);
            intentBooking.putExtra("HARGA", hargaTiket[position]);
            startActivity(intentBooking);
        });
    }

    private static class RuteAdapter extends ArrayAdapter<String> {
        private final Context context;
        private final String[] rNama;
        private final String[] rHarga;
        private final String[] rRating;

        RuteAdapter(Context c, String[] nama, String[] harga, String[] rating) {
            super(c, R.layout.item_rute, R.id.tvDriverName, nama);
            this.context = c;
            this.rNama = nama;
            this.rHarga = harga;
            this.rRating = rating;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            View row = (convertView == null) ? 
                    LayoutInflater.from(context).inflate(R.layout.item_rute, parent, false) : 
                    convertView;

            TextView myNama = row.findViewById(R.id.tvDriverName);
            TextView myHarga = row.findViewById(R.id.tvPrice);
            TextView myRating = row.findViewById(R.id.tvRating);

            myNama.setText(rNama[position]);
            myHarga.setText(rHarga[position]);
            myRating.setText(rRating[position]);

            return row;
        }
    }
}
