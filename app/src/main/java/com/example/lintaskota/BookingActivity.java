package com.example.lintaskota;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class BookingActivity extends AppCompatActivity {

    private final String[] titikCegat = {
            "Pilih Titik Jemput Poros...",
            "Makassar - Terminal Regional Daya",
            "Makassar - Depan MTOS",
            "Maros - SPBU Patung Kuda",
            "Maros - Grand Mall Maros",
            "Pangkep - Tugu Bambu Runcing",
            "Barru - SPBU Pekkae",
            "Parepare - Terminal Lumpue"
    };

    private final String[] jamBerangkat = {"08:00 WITA", "10:30 WITA", "14:00 WITA", "20:00 WITA"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        TextView tvDriverDetails = findViewById(R.id.tvDriverDetails);
        Spinner spinnerTitik = findViewById(R.id.spinnerTitik);
        Spinner spinnerJam = findViewById(R.id.spinnerJam);
        RadioGroup rgServiceType = findViewById(R.id.rgServiceType);
        RadioGroup rgPosisi = findViewById(R.id.rgPosisi);
        CheckBox cbBagasi = findViewById(R.id.cbBagasi);
        CheckBox cbAsuransi = findViewById(R.id.cbAsuransi);
        MaterialButton btnBayar = findViewById(R.id.btnBayar);

        Intent intent = getIntent();
        final String asal = intent.getStringExtra("ASAL") != null ? intent.getStringExtra("ASAL") : "";
        final String tujuan = intent.getStringExtra("TUJUAN") != null ? intent.getStringExtra("TUJUAN") : "";
        final String tanggal = intent.getStringExtra("TANGGAL") != null ? intent.getStringExtra("TANGGAL") : "";
        final String harga = intent.getStringExtra("HARGA");
        String namaTravel = intent.getStringExtra("NAMA_TRAVEL");

        if (namaTravel != null) {
            tvDriverDetails.setText(getString(R.string.driver_detail_format, namaTravel, asal, tujuan));
        }

        ArrayAdapter<String> adapterTitik = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, titikCegat);
        spinnerTitik.setAdapter(adapterTitik);

        ArrayAdapter<String> adapterJam = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, jamBerangkat);
        spinnerJam.setAdapter(adapterJam);

        btnBayar.setOnClickListener(v -> {
            if (spinnerTitik.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Harap pilih Titik Cegat!", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedService = rgServiceType.getCheckedRadioButtonId();
            int selectedPosisi = rgPosisi.getCheckedRadioButtonId();

            if (selectedService == -1 || selectedPosisi == -1) {
                Toast.makeText(this, "Harap lengkapi tipe layanan dan posisi kursi!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rbService = findViewById(selectedService);
            RadioButton rbPosisiButton = findViewById(selectedPosisi);

            StringBuilder tambahanBuilder = new StringBuilder();
            if (cbBagasi.isChecked()) tambahanBuilder.append("Bagasi Ekstra, ");
            if (cbAsuransi.isChecked()) tambahanBuilder.append("Asuransi");
            String tambahan = tambahanBuilder.toString();

            Intent intentPembayaran = new Intent(BookingActivity.this, PembayaranActivity.class);
            intentPembayaran.putExtra("RUTE", asal + " -> " + tujuan);
            intentPembayaran.putExtra("TANGGAL", tanggal);
            intentPembayaran.putExtra("TRAVEL", namaTravel);
            intentPembayaran.putExtra("LAYANAN", rbService.getText().toString());
            intentPembayaran.putExtra("POSISI", rbPosisiButton.getText().toString());
            intentPembayaran.putExtra("TAMBAHAN", tambahan);
            intentPembayaran.putExtra("HARGA", harga);
            startActivity(intentPembayaran);
        });
    }
}
