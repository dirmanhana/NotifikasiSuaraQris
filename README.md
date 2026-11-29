# Notifikasi Suara Q-RIS
 
Aplikasi Android **super ringan** yang membacakan dengan suara setiap notifikasi **uang masuk** dari aplikasi bank dan dompet digital di Indonesia. Dibuat untuk pedagang kecil dan UMKM supaya tidak tertipu bukti pembayaran QRIS palsu.
 
> Prinsipnya sederhana: **tidak ada suara berarti uang belum masuk.**
> Pembeli bisa memalsukan tangkapan layar, tapi tidak bisa memalsukan notifikasi asli dari aplikasi bank di HP penjual.
 
Contoh suara yang dibacakan:
 
> *(nada pembuka)* "Dana, masuk dua puluh lima ribu rupiah"
 
---
 
## Fitur
 
- Membacakan **sumber** (nama bank atau dompet digital) dan **nominal** uang masuk dalam bahasa Indonesia.
- Memutar **nada pembuka** sebelum nominal dibacakan.
- **100% offline.** Tanpa izin internet, tidak ada data yang dikirim ke mana pun.
- **Sangat kecil**, APK sekitar 100 KB. Tanpa library tambahan, tanpa framework.
- Jalan di **Android 6.0 ke atas**, termasuk HP jadul.
- Daftar bank dan dompet digital terdaftar yang umum di Indoneisa.
- **Anti-duplikat**: satu transaksi yang memunculkan dua notifikasi hanya dibacakan sekali.
- Notifikasi yang berisi kata keluar/kirim/top up/tarik tidak dibacakan.
- Antrean suara: kalau beberapa pembayaran masuk berdekatan, dibacakan bergiliran dan tidak saling menimpa.
## Cara kerja
 
```
Notifikasi masuk dari aplikasi bank/dompet digital
   → NotificationListenerService membaca judul & isi notifikasi
   → Package name ada di daftar aplikasi? (jika tidak, dicatat sebagai kandidat)
   → Mengandung kata "masuk/diterima/..." dan tidak ada "keluar/kirim/..."?
   → Ambil nominal "Rp ..."
   → Cek duplikat (8 detik)
   → Nada pembuka → "<Sumber>, masuk <nominal dalam kata> rupiah" (2 kali)
```
 
Aplikasi **tidak** membuka, login, atau terhubung ke aplikasi bank mana pun. Ia hanya membaca teks notifikasi yang tampil di HP.
 
---
 
## Spesifikasi minimal
 
| Komponen | Kebutuhan |
|---|---|
| Sistem operasi | **Android 6.0 (Marshmallow, API 23)** atau lebih baru |
| Ukuran APK | ± 100 KB |
| RAM / CPU | Tidak ada syarat khusus, HP paling murah pun cukup |
| Penyimpanan | Kurang dari 1 MB |
| Internet | **Tidak dibutuhkan** untuk menjalankan aplikasi |
| Mesin suara (TTS) | Mesin Text-to-Speech dengan suara **Bahasa Indonesia** (semua hp android umumnya sudah ada secara bawaan) 
| Notifikasi bank | Notifikasi aplikasi bank/dompet digital harus **aktif** di HP |
| Speaker | Volume **media** HP harus terdengar |
 
> Aplikasi sudah dicoba di Motorola G45 5G. Perangkat dan versi Android lain belum diuji menyeluruh. Laporan hasil uji di HP lain sangat membantu (lihat [Kontribusi](#kontribusi)).
 
---
 
## Pemasangan
 
1. Unduh file `.apk` dari halaman **Releases** repositori ini.
2. Simpan ke folder **Download** HP, lalu buka lewat aplikasi **File**. Hindari membuka langsung dari WhatsApp atau Telegram.
3. Izinkan pemasangan dari sumber tidak dikenal kalau diminta.
4. Buka aplikasi dan ikuti 3 langkah di layar utama:
   1. **Aktifkan akses notifikasi** (lihat [Izin notifikasi](#izin-akses-notifikasi-ditolak--setelan-terbatas)).
   2. **Izinkan jalan di latar belakang** (lihat [Mencegah aplikasi dimatikan sistem](#mencegah-aplikasi-dimatikan-sistem)).
   3. Tekan **Tes suara** untuk memastikan suara terdengar.
5. Status di layar utama harus berubah menjadi **AKTIF**.
---
 
## Mengatasi masalah umum
 
### "App not installed" / aplikasi gagal terpasang
 
Coba berurutan:
 
1. **Hapus versi lama** (kalau ada), lalu pasang ulang.
2. **Pindahkan APK ke folder Download** dan buka lewat aplikasi File, bukan dari WhatsApp/Telegram.
3. Pastikan ukuran file benar (± 100 KB) dan namanya berakhiran `.apk`, bukan `.apk.1` atau sejenisnya. Kalau aneh, unduh ulang.
4. Pastikan **ruang penyimpanan** HP tidak penuh.
5. Matikan sementara **Play Protect** (lihat bagian berikutnya).


### Diblokir Google Play Protect
 
Karena APK dipasang dari luar Play Store, Play Protect bisa menampilkan peringatan seperti *"Blokir aplikasi tidak dikenal"* atau *"Aplikasi ini tidak dikenali"*.
 
**Opsi A: Pasang tanpa mematikan Play Protect**
- Pada peringatan, pilih **Detail** (*More details*) lalu **Tetap instal** (*Install anyway*).
**Opsi B: Matikan sementara pemindaian**
1. Buka **Play Store** → ketuk **ikon profil** di kanan atas.
2. Pilih **Play Protect** → ketuk **ikon gerigi** (Setelan).
3. Matikan **Pindai aplikasi dengan Play Protect**.
4. Pasang aplikasi, lalu **nyalakan kembali** pengaturan itu.
**Kalau muncul "Aplikasi diblokir oleh Play Protect" tanpa tombol lanjut:**
- Lakukan Opsi B terlebih dahulu, lalu coba pasang lagi.
- Pada HP dengan Android versi baru, kadang muncul permintaan "Kirim aplikasi untuk dipindai". Pilih **Jangan kirim** atau **Instal tanpa memindai**.
> Aplikasi ini terbuka (kode sumber ada di repositori), tidak menggunakan internet, dan hanya membaca notifikasi. Peringatan Play Protect umumnya muncul karena aplikasi baru, kecil, dan tidak dikenal, bukan karena ditemukan kode berbahaya.
 
### Izin akses notifikasi ditolak / "setelan terbatas"
 
Di Android 13 ke atas, aplikasi yang dipasang dari luar Play Store dibatasi untuk meminta akses notifikasi. Saat diaktifkan akan muncul pesan seperti *"App was denied access"* atau *"Restricted setting"*, atau tombolnya berwarna abu-abu.
 
1. Di aplikasi, tekan **Aktifkan akses notifikasi** dan coba nyalakan sampai muncul pesan penolakan. Langkah ini perlu agar menu pembukanya muncul.
2. Buka **Setelan → Aplikasi → Lihat semua aplikasi → Notifikasi Suara Q-RIS**.
3. Ketuk **titik tiga (⋮)** di pojok kanan atas.
4. Pilih **Izinkan setelan terbatas** (*Allow restricted settings*) dan konfirmasi dengan PIN atau sidik jari.
5. Kembali ke aplikasi, tekan **Aktifkan akses notifikasi** lagi, lalu nyalakan **Notifikasi Suara Q-RIS**.
Kalau titik tiga tidak muncul:
- Pastikan sudah pernah mencoba mengaktifkan lalu ditolak, kemudian tutup dan buka kembali halaman info aplikasi.
- Hapus aplikasi, lalu pasang ulang dengan membuka APK dari aplikasi **File** (bukan dari aplikasi chat), kemudian ulangi langkah di atas.
Catatan untuk Android 6 sampai 12: tidak ada pembatasan ini, cukup aktifkan di **Setelan → Aplikasi & notifikasi → Akses notifikasi** (nama menu bisa berbeda tiap merek).
 
### Mencegah aplikasi dimatikan sistem
 
Banyak merek HP mematikan aplikasi latar belakang untuk menghemat baterai. Akibatnya suara berhenti setelah beberapa jam. Lakukan **semua** langkah yang sesuai dengan merek HP Anda:
 
**Semua merek**
- Tekan tombol **Izinkan jalan di latar belakang** di aplikasi, lalu pilih **Semua aplikasi → Notifikasi Suara Q-RIS → Jangan optimalkan**.
- **Kunci aplikasi di Recent Apps** (tahan ikon aplikasi di daftar aplikasi terbaru, lalu pilih *Kunci/Lock*).
- Jangan "Tutup semua" lewat pembersih memori atau aplikasi booster.
| Merek | Yang perlu diatur |
|---|---|
| **Xiaomi / Redmi / POCO** | Setelan → Aplikasi → Kelola aplikasi → aplikasi ini → **Mulai otomatis** (aktifkan) dan **Penghemat baterai → Tanpa batasan** |
| **Oppo / Realme / OnePlus** | Setelan → Aplikasi → aplikasi ini → **Penggunaan baterai** → izinkan **Aktivitas latar belakang** dan **Peluncuran otomatis** |
| **Vivo / iQOO** | Setelan → Baterai → **Konsumsi daya latar belakang tinggi** → izinkan aplikasi ini; juga aktifkan **Mulai otomatis** di manajer aplikasi |
| **Samsung** | Setelan → Baterai → **Batas penggunaan di latar belakang** → keluarkan aplikasi ini dari daftar *Aplikasi tidur* dan tambahkan ke **Aplikasi yang tidak pernah tidur** |
| **Infinix / Tecno / Itel** | Aplikasi *Phone Master* / *Pengelola HP* → **Manajer mulai otomatis** (aktifkan) dan batasan baterai (tidak dibatasi) |
| **Motorola** | Setelan → Aplikasi → aplikasi ini → **Baterai** → **Tidak dibatasi** |
| **Huawei / Honor** | Setelan → Baterai → **Peluncuran aplikasi** → matikan *Kelola otomatis* untuk aplikasi ini, aktifkan ketiga pilihan manual |
 
Nama menu bisa sedikit berbeda tergantung versi sistem. Kalau tidak ketemu, cari kata **"mulai otomatis"**, **"autostart"**, atau **"baterai"** di kolom pencarian Setelan.
 
### Suara tidak keluar atau logat aneh
 
- Tes dulu dengan tombol **Tes suara** di layar utama.
- Pastikan **volume media** (bukan hanya volume dering) cukup keras.
- Pastikan HP tidak dalam mode **Jangan Ganggu** yang memblokir media.
- Aplikasi memakai mesin **Text-to-Speech** bawaan HP. Pasang atau perbarui **Speech Services by Google** dari Play Store, lalu unduh data suara bahasa Indonesia:
  **Setelan → Sistem → Bahasa & input → Output text-to-speech → Mesin pilihan → ⚙ → Instal data suara → Indonesia**
  (letak menu berbeda tiap merek; cari kata *text-to-speech* di Setelan).
- Data suara hanya perlu diunduh sekali, setelah itu aplikasi berjalan offline.
### Tidak berbunyi saat ada uang masuk
 
Periksa berurutan:
 
1. Status di layar utama **AKTIF**?
2. **Notifikasi aplikasi bank/dompet digital** di HP penjual sudah **diizinkan**? (Setelan → Aplikasi → aplikasi bank → Notifikasi). Banyak bank hanya mengirim notifikasi uang masuk lewat **aplikasi merchant**-nya, bukan aplikasi biasa.
3. Pengaturan **"Sembunyikan konten sensitif"** di layar kunci bisa membuat nominal tidak terbaca pada sebagian HP. Set ke **Tampilkan semua konten notifikasi**.
4. Aplikasinya sudah ada di daftar? Kalau muncul tulisan *"Ada notifikasi uang masuk dari aplikasi yang belum terdaftar"* di layar utama, tekan **Tambahkan** (lihat bagian berikut).
5. Isi notifikasinya memakai kata lain, misalnya bukan "masuk/diterima/menerima". Lihat bagian [Menyesuaikan kata kunci](#menyesuaikan-kata-kunci-dan-daftar-aplikasi).
6. Aplikasi dimatikan sistem. Ulangi bagian [Mencegah aplikasi dimatikan sistem](#mencegah-aplikasi-dimatikan-sistem).
---
 
## Menambah bank atau dompet digital baru
 
Daftar bawaan ada di `app/src/main/java/com/soundbox/qris/Apps.java`. Banyak package name di daftar itu **belum diverifikasi** dan dibuat berdasarkan perkiraan. Entri yang salah tidak berbahaya, hanya tidak pernah cocok.
 
**Dari dalam aplikasi (tanpa edit kode)**
1. Terima satu notifikasi uang masuk dari aplikasi tersebut.
2. Buka **Notifikasi Suara Q-RIS**. Akan muncul keterangan *"Ada notifikasi uang masuk dari aplikasi yang belum terdaftar: …"*.
3. Tekan **Tambahkan** hanya jika itu memang aplikasi bank atau dompet digital resmi Anda.
4. Notifikasi berikutnya dari aplikasi itu akan dibacakan.
Penambahan sengaja dibuat manual supaya aplikasi lain (chat, promo) tidak bisa menyamar sebagai notifikasi pembayaran.
 
**Dari kode**
```java
a("package.name.aplikasi", "Nama yang diucapkan");
```
Package name asli bisa dilihat lewat Logcat dengan filter `SoundBox` (semua notifikasi yang lewat tercatat dengan package-nya) atau lewat alamat Play Store aplikasi (`...details?id=<package name>`).
 
## Menyesuaikan kata kunci
 
Di `NotifService.java`:
- `MASUK` adalah kata yang menandakan uang masuk (`masuk`, `diterima`, `menerima`, ...).
- `KELUAR` adalah kata yang membuat notifikasi diabaikan (`kirim`, `top up`, `tarik`, ...).
Tambahkan kata sesuai format notifikasi bank Anda.
 
## Mengganti nada pembuka
 
Ganti file `app/src/main/res/raw/nada_masuk.mp3` dengan file Anda sendiri (nama file harus sama, huruf kecil). Disarankan **mono, 96 kbps, durasi 1 sampai 3 detik** supaya APK tetap kecil.
 
---
 
## Membangun dari sumber
 
### Android Studio
1. Buka folder proyek di Android Studio (Gradle akan sinkron otomatis).
2. **Build → Build APK(s)**.
 
Konfigurasi: `minSdk 23`, `targetSdk 34`, Java 8, tanpa dependensi.
 
### Command line (tanpa Android Studio)
Cukup Java JDK dan Android SDK build tools (`aapt`, `zipalign`, `apksigner`, `dx`/`d8`) serta `android.jar` API 23 atau lebih baru. Tahapnya: `aapt package` (res + manifest, hasilkan `R.java`) → `javac` → `dx`/`d8` → `aapt add classes.dex` → `zipalign` → `apksigner sign`.
 
> **Jangan unggah file keystore (`*.keystore`, `*.jks`) ke repositori publik.** Simpan kunci tanda tangan Anda di tempat aman. Kunci yang sama dibutuhkan agar pembaruan bisa menimpa versi lama. Berkas `.gitignore` di proyek ini sudah mengecualikannya.
 
---
 
## Privasi dan keamanan
 
- Tidak ada izin **INTERNET**. Aplikasi tidak bisa mengirim data keluar HP.
- Satu-satunya izin khusus adalah **akses notifikasi**, dipakai hanya untuk membaca teks notifikasi dari aplikasi di daftar.
- Notifikasi dari aplikasi yang tidak ada di daftar tidak dibacakan dan tidak disimpan. Hanya nama paket dan label aplikasi **kandidat** yang disimpan lokal supaya bisa ditawarkan untuk ditambahkan.
- Tidak ada penyimpanan riwayat transaksi.

  
## Batasan yang perlu diketahui
 
- Aplikasi mendeteksi **notifikasi** uang masuk, bukan memverifikasi ke bank. Kalau notifikasi tertunda karena sinyal HP penjual, suara juga tertunda.
- Aplikasi bank yang notifikasinya dimatikan, atau yang tidak mengirim notifikasi untuk transaksi tertentu, tidak akan terdeteksi.
- Untuk nominal besar, tetap sebaiknya **cek saldo langsung** di aplikasi bank.
- Format notifikasi tiap bank bisa berubah kapan saja saat aplikasinya diperbarui.
- Package name pada `Apps.java` belum seluruhnya diverifikasi.
## Kontribusi
 
Kontribusi sangat diterima, terutama:
- Package name dan format notifikasi **yang sudah diverifikasi** dari aplikasi bank/dompet digital/merchant.
- Laporan uji di berbagai merek dan versi Android.
- Perbaikan pembacaan nominal dan kata kunci.
Saat membuat *issue*, sertakan merek HP, versi Android, nama aplikasi bank, dan contoh teks notifikasi (**hilangkan data pribadi dan nomor rekening**).
 

Aplikasi ini alat bantu dan tidak berafiliasi dengan bank, dompet digital, atau penyelenggara QRIS mana pun. Nama merek yang disebut hanya untuk keperluan identifikasi aplikasi. Penggunaan sepenuhnya menjadi tanggung jawab pengguna.
 
