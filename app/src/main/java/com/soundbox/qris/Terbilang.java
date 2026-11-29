package com.soundbox.qris;

final class Terbilang {
    private static final String[] S = {"", "satu", "dua", "tiga", "empat", "lima", "enam",
            "tujuh", "delapan", "sembilan", "sepuluh", "sebelas"};

    static String of(long n) {
        if (n == 0) return "nol";
        return t(n).trim().replaceAll("\\s+", " ");
    }

    private static String t(long n) {
        if (n < 12) return S[(int) n];
        if (n < 20) return S[(int) (n - 10)] + " belas";
        if (n < 100) return S[(int) (n / 10)] + " puluh " + t(n % 10);
        if (n < 200) return "seratus " + t(n - 100);
        if (n < 1000) return S[(int) (n / 100)] + " ratus " + t(n % 100);
        if (n < 2000) return "seribu " + t(n - 1000);
        if (n < 1000000L) return t(n / 1000) + " ribu " + t(n % 1000);
        if (n < 1000000000L) return t(n / 1000000L) + " juta " + t(n % 1000000L);
        if (n < 1000000000000L) return t(n / 1000000000L) + " miliar " + t(n % 1000000000L);
        return t(n / 1000000000000L) + " triliun " + t(n % 1000000000000L);
    }
}
