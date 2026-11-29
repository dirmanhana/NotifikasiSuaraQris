package com.soundbox.qris;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status, cand;
    private Button add;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 40, 40, 40);

        status = new TextView(this);
        status.setTextSize(22);
        root.addView(status);

        root.addView(btn("1. Aktifkan akses notifikasi", new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
            }
        }));
        root.addView(btn("2. Izinkan jalan di latar belakang", new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS));
            }
        }));
        root.addView(btn("Tes suara", new View.OnClickListener() {
            public void onClick(View v) {
                Speaker.get(MainActivity.this).say("Dana, masuk dua puluh lima ribu rupiah");
            }
        }));
        cand = new TextView(this);
        cand.setPadding(0, 30, 0, 0);
        root.addView(cand);
        add = btn("Tambahkan", new View.OnClickListener() {
            public void onClick(View v) {
                SharedPreferences sp = getSharedPreferences("sb", MODE_PRIVATE);
                String p = sp.getString("cand", null);
                if (p == null) return;
                sp.edit().putString("c_" + p, sp.getString("cand_name", p)).remove("cand").apply();
                onResume();
            }
        });
        root.addView(add);
        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        String s = Settings.Secure.getString(getContentResolver(), "enabled_notification_listeners");
        boolean on = s != null && s.contains(getPackageName());
        status.setText(on ? "AKTIF" : "BELUM AKTIF");
        SharedPreferences sp = getSharedPreferences("sb", MODE_PRIVATE);
        String p = sp.getString("cand", null);
        if (p == null) {
            cand.setText("");
            add.setVisibility(View.GONE);
        } else {
            cand.setText("Ada notifikasi uang masuk dari aplikasi yang belum terdaftar: "
                    + sp.getString("cand_name", p)
                    + "\nTambahkan hanya jika ini aplikasi bank/dompet digital resmi Anda.");
            add.setVisibility(View.VISIBLE);
        }
    }

    private Button btn(String t, View.OnClickListener l) {
        Button x = new Button(this);
        x.setText(t);
        x.setOnClickListener(l);
        return x;
    }
}
