# Sistem Pendataan Kendaraan (Java GUI Swing)

Aplikasi desktop berbasis Java Swing untuk mengelola data kendaraan dan pemilik secara efisien. Proyek ini dibuat menggunakan rancangan antarmuka yang bersih (modern flat UI dengan sudut tumpul/rounded corner) dan menggunakan penyimpanan dalam memori (*in-memory*) berbasis `ArrayList`.

## 🚀 Fitur Utama

Aplikasi ini memiliki beberapa modul utama yang saling terintegrasi:

1. **Dashboard (Menu Utama)**
   - Desain modern dan minimalis.
   - Navigasi interaktif ke seluruh modul aplikasi dengan efek hover yang halus.

2. **Kelola Data Pemilik (`FormDataPemilik`)**
   - Pencatatan informasi pemilik kendaraan meliputi:
     - ID Pemilik
     - Nama Pemilik
     - NIK (Nomor Induk Kependudukan)
     - Alamat
     - No. Telepon
   - Operasi CRUD lengkap (Simpan, Ubah, Hapus, dan Reset Form).

3. **Kelola Data Kendaraan (`FormDataKendaraanFrame`)**
   - Pencatatan detail kendaraan meliputi:
     - Plat Nomor (dengan validasi format)
     - Merk Kendaraan
     - Tipe Kendaraan
     - Tahun Pembuatan
     - Warna Kendaraan
     - Tanggal Jatuh Tempo Pajak
     - Relasi ke Pemilik (melalui dropdown ID Pemilik yang dinamis)
   - Operasi CRUD lengkap dengan tabel visual.

4. **Pengingat Pajak (`PengingatPajakFrame`)**
   - Fitur analisis otomatis untuk memantau status pajak kendaraan berdasarkan tanggal hari ini:
     - 🔴 **Terlambat**: Pajak telah melewati tanggal jatuh tempo.
     - 🟡 **Segera Bayar**: Pajak akan jatuh tempo dalam waktu kurang dari atau sama dengan 30 hari (≤ 30 hari).
     - 🟢 **Aman**: Pajak masih aktif dan jatuh tempo lebih dari 30 hari (≥ 30 hari).

5. **Pencarian Kendaraan (`PencarianKendaraanFrame`)**
   - Fitur pencarian cepat data kendaraan berdasarkan kata kunci tertentu untuk memudahkan pelacakan data.

---

## 🛠️ Teknologi & Dependensi

* **Bahasa Pemrograman**: Java (JDK 24 / compatible dengan versi JDK modern lainnya)
* **GUI Framework**: Java Swing & AWT (NetBeans GUI Builder / Matisse)
* **Penyimpanan Data**: In-Memory Collection (`ArrayList` via `DataArrayList`)
* **Pustaka Pihak Ketiga**: `JCalendar` (untuk komponen input tanggal/date chooser)

---

## ⚙️ Cara Menjalankan Proyek

### Prasyarat
* Java Development Kit (JDK) versi 11 ke atas terinstal di sistem Anda.
* NetBeans IDE (direkomendasikan) atau IDE Java lainnya yang mendukung proyek berbasis Apache Ant.

### Langkah-langkah
1. **Clone Repositori**:
   ```bash
   git clone https://github.com/agungmardika/Java-GUI-Sistem-Pendataan-Kendaraan.git
   cd Java-GUI-Sistem-Pendataan-Kendaraan
   ```

2. **Buka Proyek di NetBeans**:
   * Pilih menu **File > Open Project**.
   * Arahkan ke direktori proyek hasil clone, lalu klik **Open**.

3. **Konfigurasi Library / Dependensi**:
   * Proyek ini membutuhkan library `jcalendar-1.4.jar` untuk memilih tanggal jatuh tempo pajak.
   * Pastikan file JAR `jcalendar` ditambahkan ke dalam **Libraries** proyek melalui klik kanan pada folder **Libraries** di NetBeans -> **Add JAR/Folder**.

4. **Jalankan Aplikasi**:
   * Cari file [HomeFrame.java](file:///d:/ProjekPemlan/src/projekpemlan/HomeFrame.java) di dalam package `projekpemlan`.
   * Klik kanan pada file tersebut dan pilih **Run File** (atau tekan `Shift + F6`).
