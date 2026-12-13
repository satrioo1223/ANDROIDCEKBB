# CEK BB (Aplikasi Cek Berat Badan)

Aplikasi Android sederhana untuk membantu pengguna memeriksa berat badan ideal
berdasarkan nilai **Indeks Massa Tubuh (IMT/BMI)**. Pengguna cukup memasukkan
nama, berat badan, dan tinggi badan, lalu aplikasi akan menampilkan status berat
badan serta status obesitas secara otomatis.

---

## Deskripsi Aplikasi

**CEK BB** adalah aplikasi Android yang dikembangkan menggunakan bahasa
pemrograman **Java** di Android Studio. Aplikasi ini menghitung nilai BMI
menggunakan rumus:

```
BMI = Berat Badan (kg) / (Tinggi Badan dalam meter)²
```

Setelah nilai BMI dihitung, aplikasi menampilkan dua informasi utama, yaitu
**status berat badan** (ideal atau kurang ideal) dan **status obesitas**
(obesitas atau tidak obesitas).

Aplikasi terdiri dari dua halaman:

1. **Halaman Input** – tempat pengguna mengisi nama, berat badan, dan tinggi badan.
2. **Halaman Hasil** – menampilkan nama dan hasil penilaian berat badan.

---

## Latar Belakang Pembuatan

Berat badan ideal merupakan salah satu indikator penting dalam menjaga kesehatan.
Banyak orang kesulitan menghitung dan menafsirkan nilai BMI secara manual.
Melalui aplikasi **CEK BB**, proses pengecekan berat badan dibuat lebih mudah,
cepat, dan dapat dilakukan langsung melalui ponsel Android.

Aplikasi ini dibuat sebagai bagian dari pembelajaran dan tugas mata pelajaran
Pengembangan Perangkat Lunak dan Gim (PPLG) di SMK Negeri 2 Surakarta.

---

## Tujuan Aplikasi

- Membantu pengguna menghitung nilai BMI secara otomatis.
- Memberikan informasi status berat badan ideal atau kurang ideal.
- Memberikan informasi status obesitas berdasarkan nilai BMI.
- Menjadi media pembelajaran penerapan pemrograman Android menggunakan Java.

---

## Fitur Aplikasi

Fitur yang tersedia pada aplikasi ini:

- **Input data pengguna** berupa nama, berat badan (kg), dan tinggi badan (cm).
- **Validasi data**: aplikasi menampilkan pesan peringatan jika ada data yang
  belum diisi.
- **Perhitungan BMI otomatis** menggunakan rumus berat badan dibagi kuadrat
  tinggi badan dalam meter.
- **Penilaian status berat badan**:
  - `BB IDEAL` jika nilai BMI berada pada rentang 18,5 – 24,9.
  - `KURANG IDEAL` jika nilai BMI di luar rentang tersebut.
- **Penilaian status obesitas**:
  - `OBESITAS` jika nilai BMI ≥ 30.
  - `TIDAK OBESITAS` jika nilai BMI < 30.
- **Halaman hasil** yang menampilkan nama pengguna beserta status berat badan.
- **Tombol Kembali** untuk kembali ke halaman input.
- **Form otomatis kosong kembali** saat pengguna kembali ke halaman input.

---

## Teknologi dan Bahasa Pemrograman

| Kategori | Keterangan |
| --- | --- |
| Bahasa pemrograman | Java |
| Platform | Android |
| Build system | Gradle (Kotlin DSL `.kts`) |
| Android Gradle Plugin | 8.11.2 |
| Gradle Wrapper | 8.13 |
| Compile SDK / Target SDK | 36 |
| Minimum SDK | 24 (Android 7.0) |
| Arsitektur komponen | Activity (AndroidX) |
| Library utama | AndroidX AppCompat, Material Components, ConstraintLayout, Activity |

---

## Software yang Digunakan

- **Android Studio** – untuk membuka, mengedit, dan menjalankan proyek.
- **JDK 11** atau lebih baru – untuk kebutuhan kompilasi Gradle.
- **Android SDK** – sesuai versi yang dikonfigurasi pada proyek.
- **Git** (opsional) – untuk version control.

---

## Persyaratan Menjalankan Aplikasi

- Android Studio versi terbaru (disarankan mendukung AGP 8.11.2).
- Android SDK Platform 36 terpasang melalui SDK Manager.
- JDK 11 atau lebih baru.
- Perangkat Android minimal **Android 7.0 (API 24)**, atau Emulator Android
  Studio.
- Koneksi internet untuk mengunduh dependensi Gradle saat pertama kali build.

---

## Cara Membuka dan Menjalankan Proyek

1. **Clone repository** ini ke komputer:

   ```bash
   git clone https://github.com/satrioo1223/ANDROIDCEKBB.git
   ```

2. Buka **Android Studio**.
3. Pilih **File → Open**, lalu arahkan ke folder hasil clone.
4. Tunggu proses **Gradle Sync** selesai.
   - Jika diminta membuat file `local.properties`, biarkan Android Studio
     membuatnya secara otomatis (file ini berisi lokasi Android SDK lokal dan
     tidak perlu diunggah ke GitHub).
5. Pilih perangkat/emulator Android.
6. Klik tombol **Run** (▶) untuk menjalankan aplikasi.
7. Build APK dapat dilakukan melalui menu
   **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

---

## Struktur Folder Proyek

```text
ProjectAndroidCekBB/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/projectandroidcekbb/
│   │   │   │   ├── MainActivity.java    # Halaman input data
│   │   │   │   └── maindua.java         # Halaman hasil perhitungan
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml # Layout halaman input
│   │   │   │   │   └── xmldua.xml        # Layout halaman hasil
│   │   │   │   ├── drawable/            # Aset ikon
│   │   │   │   ├── mipmap-*/            # Ikon launcher
│   │   │   │   ├── values/              # String, warna, tema
│   │   │   │   └── xml/                 # Aturan backup data
│   │   │   └── AndroidManifest.xml       # Konfigurasi aplikasi
│   │   ├── test/                        # Unit test
│   │   └── androidTest/                  # Instrumented test
│   ├── build.gradle.kts                 # Konfigurasi modul app
│   └── proguard-rules.pro
├── gradle/
│   ├── libs.versions.toml               # Version catalog dependensi
│   └── wrapper/                         # Gradle Wrapper
├── build.gradle.kts                     # Konfigurasi build utama
├── settings.gradle.kts                  # Pengaturan proyek
├── gradle.properties
├── gradlew / gradlew.bat                # Skrip Gradle Wrapper
├── .gitignore
└── README.md
```

---

## Screenshot Tampilan Aplikasi

Screenshot tampilan aplikasi belum disertakan pada repository ini. Untuk
menambahkan, jalankan aplikasi lalu ambil tangkapan layar, simpan gambarnya ke
folder `docs/screenshots/`, dan tambahkan pada bagian ini.

<!-- Contoh penambahan screenshot:
![Halaman Input](docs/screenshots/input.png)
![Halaman Hasil](docs/screenshots/hasil.png)
-->

---

## Identitas Pembuat

| Keterangan | Data |
| --- | --- |
| Nama | Satrio Wibowo |
| Kelas | XII PPLG A |
| Nomor Absen | 32 |
| Jurusan | Pengembangan Perangkat Lunak dan Gim (PPLG) |
| Sekolah | SMK Negeri 2 Surakarta |

---

## Lisensi

Proyek ini dibuat untuk keperluan pembelajaran dan tugas sekolah.
