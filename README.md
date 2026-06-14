# Student Management System — Java GUI Application

Platform aplikasi desktop berbasis Java yang dirancang untuk mengelola data biodata mahasiswa dan kalkulasi nilai akademik secara terintegrasi. Proyek ini dibangun menggunakan pustaka native Abstract Window Toolkit (AWT) untuk mendemonstrasikan implementasi perancangan antarmuka grafis (GUI) yang terstruktur, penanganan aksi pengguna (Event Handling), serta penerapan pilar Pemrograman Berorientasi Objek (OOP).

---

## Cakupan Fitur & Solusi Teknis

Proyek ini terbagi menjadi dua modul utama yang menyelesaikan kendala kebutuhan fungsionalitas manajemen data akademis secara lokal:

* **Modul Form Biodata Mahasiswa (`TugasLayoutBiodata`)**: 
  * Menggunakan kombinasi tata letak `BorderLayout`, `FlowLayout`, dan `GridLayout` untuk membangun struktur komponen formulir input (NIM, Nama, Program Studi, Fakultas, Email) yang simetris dan responsif terhadap dimensi jendela aplikasi.
  * Implementasi penutupan jendela aplikasi secara aman melalui metode *window closing delegation* menggunakan kelas `WindowAdapter`.

* **Modul Kalkulasi Nilai Mahasiswa (`TugasNilaiMahasiswa`)**:
  * Menyediakan antarmuka input nilai akademis komponen Tugas, UTS, dan UAS menggunakan tipe data presisi tinggi (`double`).
  * **Event Handling & Data Validation**: Menggunakan penanganan aksi klik (`ActionListener`) untuk memeriksa validitas data masukan (*empty field validation*). Jika masukan kosong, sistem akan menghentikan proses kalkulasi secara aman dan menampilkan pesan peringatan langsung pada antarmuka.
  * **Otomatisasi Nilai Akhir & Klasifikasi Grade**: Melakukan perhitungan matematis secara *real-time* untuk menentukan Nilai Akhir beserta konversi *Grade* alfabetik berdasarkan standar evaluasi akademik.
  * Fungsi reset state yang membersihkan seluruh field masukan secara simultan untuk mengembalikan kondisi aplikasi ke keadaan semula (*initial state*).

---

## Penerapan Konsep Pemrograman Berorientasi Objek (OOP)

* **Encapsulation (Enkapsulasi)**: Penerapan visibilitas berkas kustom dan variabel komponen (`private TextField`, `private Label`) untuk membatasi akses langsung dari luar kelas, di mana mutasi data hanya diizinkan melalui handler internal kelas yang bersangkutan.
* **Inheritance (Pewarisan)**: Mewarisi karakteristik objek grafis tingkat tinggi dari kelas fundamental Java melalui instruksi `extends Frame` guna memperluas fungsionalitas penamaan jendela, pengaturan tata letak, dan visibilitas aplikasi.
* **Polymorphism (Polimorfisme) & Anonymous Inner Class**: Mengimplementasikan antarmuka perilaku kustom menggunakan kelas anonim untuk `ActionListener` dan `WindowAdapter`, memungkinkan pendefinisian metode spesifik `actionPerformed` dan `windowClosing` per instansiasi objek komponen.

---

## Teknologi yang Digunakan

* **Java Development Kit (JDK) 21 / Standard Edition (Java SE)**: Runtime lingkungan utama pengembangan sistem.
* **Java AWT (Abstract Window Toolkit)**: Pustaka native untuk merender komponen grafis jendela desktop, label, bidang teks, dan tombol aksi.

---

## Struktur Repositori

```text
├── TugasLayoutBiodata.java    # Kode sumber untuk modul formulir biodata mahasiswa
└── TugasNilaiMahasiswa.java   # Kode sumber untuk modul kalkulator evaluasi akademik mahasiswa
