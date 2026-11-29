package com.soundbox.qris;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NotifService extends NotificationListenerService {

    private static final String[] MASUK = {"masuk", "diterima", "menerima", "terima", "received", "kredit"};
    private static final String[] KELUAR = {"keluar", "dikirim", "mengirim", "kirim", "bayar ke",
            "pembayaran ke", "top up", "topup", "tarik", "debit"};
    private static final Pattern RP = Pattern.compile("(?:Rp|IDR)\\.?\\s*([0-9][0-9.,]*)", Pattern.CASE_INSENSITIVE);

    private final HashMap<String, Long> recent = new HashMap<>();

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        String pkg = sbn.getPackageName();
        Notification n = sbn.getNotification();
        if (n == null) return;
        Bundle e = n.extras;
        String text = str(e.getCharSequence(Notification.EXTRA_TITLE)) + " "
                + str(e.getCharSequence(Notification.EXTRA_TEXT)) + " "
                + str(e.getCharSequence(Notification.EXTRA_BIG_TEXT));
        Log.d("SoundBox", pkg + " | " + text);

        if (pkg.equals(getPackageName())) return;

        String low = text.toLowerCase(Locale.ROOT);
        if (!has(low, MASUK) || has(low, KELUAR)) return;

        long nominal = nominal(text);
        if (nominal <= 0) return;

        SharedPreferences sp = getSharedPreferences("sb", MODE_PRIVATE);
        String sumber = Apps.NAMES.get(pkg);
        if (sumber == null) sumber = sp.getString("c_" + pkg, null);
        if (sumber == null) {
            sp.edit().putString("cand", pkg).putString("cand_name", label(pkg)).apply();
            return;
        }

        String key = pkg + nominal;
        long now = System.currentTimeMillis();
        synchronized (recent) {
            Long last = recent.get(key);
            if (last != null && now - last < 8000) return;
            recent.put(key, now);
        }

        Speaker.get(this).say(sumber + ", masuk " + Terbilang.of(nominal) + " rupiah");
    }

    public void onListenerDisconnected() {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            try {
                NotificationListenerService.class
                        .getMethod("requestRebind", android.content.ComponentName.class)
                        .invoke(null, new android.content.ComponentName(this, NotifService.class));
            } catch (Exception ignored) { }
        }
    }

    private String label(String pkg) {
        try {
            return getPackageManager().getApplicationLabel(
                    getPackageManager().getApplicationInfo(pkg, 0)).toString();
        } catch (Exception ex) {
            return pkg;
        }
    }

    private static long nominal(String text) {
        Matcher m = RP.matcher(text);
        if (!m.find()) return 0;
        String s = m.group(1).replaceAll("[.,]\\d{2}$", "").replaceAll("[^0-9]", "");
        try { return s.isEmpty() ? 0 : Long.parseLong(s); } catch (Exception ex) { return 0; }
    }

    private static boolean has(String s, String[] keys) {
        for (String k : keys) if (s.contains(k)) return true;
        return false;
    }

    private static String str(CharSequence c) { return c == null ? "" : c.toString(); }
}
