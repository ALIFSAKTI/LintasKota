package com.example.lintaskota;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Spinner spFrom, spTo;
    private TextView tvDate, tvDateStatus;
    private LinearLayout layoutDate;
    private MaterialButton btnSearch, btnLanguage;
    private com.google.android.material.button.MaterialButton btnSwap;
    private Calendar calendar = Calendar.getInstance();
    private BottomNavigationView bottomNavigation;
    private MaterialCardView cardActiveTicket;

    private LinearLayout layoutRecentSearch;
    private MaterialCardView cardRecentSearch;
    private TextView tvRecentRoute;
    private TextView chipPopuler1, chipPopuler2, chipPopuler3;

    private String[] cities = {"Kepulauan Selayar", "Bulukumba", "Bantaeng", "Jeneponto", "Takalar", "Gowa", "Makassar", "Maros", "Pangkajene dan Kepulauan", "Barru",
            "Pare-pare", "Wajo", "Soppeng", "Sinjai", "Bone", "Luwu", "Palopo", "Luwu Utara", "Luwu Timur"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        loadLocale();

        setContentView(R.layout.activity_main);

        spFrom = findViewById(R.id.spFrom);
        spTo = findViewById(R.id.spTo);
        tvDate = findViewById(R.id.tvDate);
        tvDateStatus = findViewById(R.id.tvDateStatus);
        layoutDate = findViewById(R.id.layoutDate);
        btnSearch = findViewById(R.id.btnSearch);
        btnLanguage = findViewById(R.id.btnLanguage);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        cardActiveTicket = findViewById(R.id.cardActiveTicket);
        btnSwap = findViewById(R.id.btnSwap);

        layoutRecentSearch = findViewById(R.id.layoutRecentSearch);
        cardRecentSearch = findViewById(R.id.cardRecentSearch);
        tvRecentRoute = findViewById(R.id.tvRecentRoute);
        chipPopuler1 = findViewById(R.id.chipPopuler1);
        chipPopuler2 = findViewById(R.id.chipPopuler2);
        chipPopuler3 = findViewById(R.id.chipPopuler3);

        ArrayAdapter<String> adapterKota = new ArrayAdapter<String>(
                this,
                R.layout.spinner_item,
                cities
        );
        adapterKota.setDropDownViewResource(R.layout.spinner_dropdown_item);

        spFrom.setAdapter(adapterKota);
        spTo.setAdapter(adapterKota);

        spFrom.setSelection(6);
        spTo.setSelection(16);

        updateDateLabel();

        loadRecentSearch();

        layoutDate.setOnClickListener(v -> showDatePicker());

        btnLanguage.setOnClickListener(v -> showLanguageDialog());

        View.OnClickListener chipListener = v -> {
            TextView clickedChip = (TextView) v;
            String kotaPilihan = clickedChip.getText().toString();
            for (int i = 0; i < cities.length; i++) {
                if (cities[i].equals(kotaPilihan)) {
                    spFrom.setSelection(i);
                    break;
                }
            }
        };
        chipPopuler1.setOnClickListener(chipListener);
        chipPopuler2.setOnClickListener(chipListener);
        chipPopuler3.setOnClickListener(chipListener);

        btnSwap.setOnClickListener(v -> {
            int indexAsal = spFrom.getSelectedItemPosition();
            int indexTujuan = spTo.getSelectedItemPosition();

            spFrom.setSelection(indexTujuan);
            spTo.setSelection(indexAsal);

            Toast.makeText(MainActivity.this, "Rute ditukar", Toast.LENGTH_SHORT).show();
        });

        btnSearch.setOnClickListener(v -> {
            String asal = spFrom.getSelectedItem().toString();
            String tujuan = spTo.getSelectedItem().toString();
            String tanggal = tvDate.getText().toString();

            if (asal.equals(tujuan)) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("Rute Tidak Valid");
                builder.setMessage("Kota Asal dan Tujuan tidak boleh sama. Silakan pilih kota yang berbeda.");
                builder.setPositiveButton("OK", null);
                builder.show();
            } else {
                SharedPreferences prefs = getSharedPreferences("LintasKotaPrefs", MODE_PRIVATE);
                prefs.edit()
                        .putString("LAST_FROM", asal)
                        .putString("LAST_TO", tujuan)
                        .apply();

                Intent intent = new Intent(MainActivity.this, RuteActivity.class);
                intent.putExtra("ASAL", asal);
                intent.putExtra("TUJUAN", tujuan);
                intent.putExtra("TANGGAL", tanggal);
                startActivity(intent);
            }
        });

        android.widget.AdapterView.OnItemSelectedListener cityValidationListener = new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                if (spFrom.getSelectedItemPosition() == spTo.getSelectedItemPosition()) {
                    Toast.makeText(MainActivity.this, "Peringatan: Kota asal dan tujuan sama!", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        };
        spFrom.setOnItemSelectedListener(cityValidationListener);
        spTo.setOnItemSelectedListener(cityValidationListener);

        cardActiveTicket.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailTiketActivity.class);
            startActivity(intent);
        });

        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_pesan) {
                Intent intent = new Intent(MainActivity.this, DetailTiketActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_riwayat) {
                Intent intent = new Intent(MainActivity.this, RiwayatActivity.class);
                startActivity(intent);
                return true;
            }
            return false;
        });

        bottomNavigation.setSelectedItemId(R.id.nav_home);
    }

    private void loadRecentSearch() {
        SharedPreferences prefs = getSharedPreferences("LintasKotaPrefs", MODE_PRIVATE);
        String lastFrom = prefs.getString("LAST_FROM", null);
        String lastTo = prefs.getString("LAST_TO", null);

        if (lastFrom != null && lastTo != null) {
            layoutRecentSearch.setVisibility(View.VISIBLE);
            tvRecentRoute.setText(lastFrom + " → " + lastTo);

            cardRecentSearch.setOnClickListener(v -> {
                for (int i = 0; i < cities.length; i++) {
                    if (cities[i].equals(lastFrom)) spFrom.setSelection(i);
                    if (cities[i].equals(lastTo)) spTo.setSelection(i);
                }
                Toast.makeText(this, "Riwayat dimuat", Toast.LENGTH_SHORT).show();
            });
        } else {
            layoutRecentSearch.setVisibility(View.GONE);
        }
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateDateLabel();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    private void updateDateLabel() {
        String myFormat = "EEE, dd MMM";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.getDefault());
        tvDate.setText(sdf.format(calendar.getTime()));

        Calendar today = Calendar.getInstance();
        Calendar target = (Calendar) calendar.clone();

        today.set(Calendar.HOUR_OF_DAY, 0);
        today.set(Calendar.MINUTE, 0);
        today.set(Calendar.SECOND, 0);
        today.set(Calendar.MILLISECOND, 0);

        target.set(Calendar.HOUR_OF_DAY, 0);
        target.set(Calendar.MINUTE, 0);
        target.set(Calendar.SECOND, 0);
        target.set(Calendar.MILLISECOND, 0);

        long diff = target.getTimeInMillis() - today.getTimeInMillis();
        long days = diff / (24 * 60 * 60 * 1000);

        if (days == 0) {
            tvDateStatus.setText("Hari Ini");
        } else if (days == 1) {
            tvDateStatus.setText("Besok");
        } else if (days == 2) {
            tvDateStatus.setText("Lusa");
        } else {
            tvDateStatus.setText("");
        }
    }

    private void showLanguageDialog() {
        String[] languages = {"Bahasa Indonesia", "English"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.change_language));
        builder.setSingleChoiceItems(languages, -1, (dialog, which) -> {
            if (which == 0) {
                setLocale("in");
            } else {
                setLocale("en");
            }
            recreate();
            dialog.dismiss();
        });
        builder.show();
    }

    private void setLocale(String lang) {
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());

        getSharedPreferences("Settings", MODE_PRIVATE)
                .edit()
                .putString("My_Lang", lang)
                .apply();
    }

    private void loadLocale() {
        String language = getSharedPreferences("Settings", MODE_PRIVATE)
                .getString("My_Lang", "in");
        setLocale(language);
    }
}