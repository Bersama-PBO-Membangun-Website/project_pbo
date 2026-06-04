# Project PBO - Website Inventory Smartphone
Project ini merupakan website inventory smartphone yang dibuat untuk memenuhi tugas mata kuliah Pemrograman Berorientasi Objek (PBO). Website ini digunakan untuk mengelola data smartphone, seperti merek, tipe, RAM, storage, kategori gaming, refresh rate, harga, dan stok barang.

## Deskripsi Project
Website Inventory Smartphone ini dibuat menggunakan Java Spring Boot dengan database MySQL. Sistem ini memiliki fitur utama untuk menampilkan data smartphone, mencari data, menambahkan data baru, mengedit data, dan menghapus data barang.
Project ini bertujuan untuk menerapkan konsep Pemrograman Berorientasi Objek dalam pengembangan aplikasi berbasis web, serta menghubungkan aplikasi Java dengan database MySQL.

## Fitur Website
* Menampilkan daftar data smartphone
* Menambahkan data smartphone
* Mengedit data smartphone
* Menghapus data smartphone
* Mencari data berdasarkan merek, tipe, RAM, storage, harga, dan data lainnya
* Menampilkan stok barang
* Menggunakan pop up konfirmasi saat menghapus data
* Menggunakan tampilan web yang sederhana dan mudah digunakan

## Teknologi yang Digunakan
* Java
* Spring Boot
* MySQL
* Thymeleaf
* Bootstrap
* HTML
* CSS
* JavaScript
* Maven

## Struktur Data Smartphone
Data smartphone yang digunakan dalam project ini terdiri dari:
* ID
* Merek
* Tipe
* RAM
* Storage
* Gaming
* Refresh Rate
* Harga
* Stok

## Database
Project ini menggunakan database MySQL dengan tabel utama bernama `smartphone`.
Contoh kolom pada tabel:
| Kolom   | Tipe Data | Keterangan            |
| ------- | --------- | --------------------- |
| id      | int       | Primary key           |
| merek   | varchar   | Merek smartphone      |
| type    | varchar   | Tipe smartphone       |
| ram     | int       | Kapasitas RAM         |
| storage | int       | Kapasitas penyimpanan |
| gaming  | int       | 0 = No, 1 = Yes       |
| refresh | int       | Refresh rate layar    |
| harga   | int       | Harga smartphone      |
| stok    | int       | Jumlah stok barang    |

## Cara Menjalankan Project
1. Clone repository ini:
```bash
git clone https://github.com/Bersama-PBO-Membangun-Website/project_pbo.git
```

2. Masuk ke folder project:
```bash
cd project_pbo
```
3. Buka project menggunakan VSCode atau IDE lain.
4. Import database MySQL yang sudah disediakan.
5. Sesuaikan konfigurasi database pada file:

```properties
src/main/resources/application.properties
```
Contoh konfigurasi:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/db_smartphone2
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

6. Jalankan project Spring Boot.
7. Buka browser dan akses:
```txt
http://localhost:8080
```

## Tujuan Project
Project ini dibuat untuk menerapkan materi PBO, seperti:
* Class dan Object
* Enkapsulasi
* Inheritance
* Polimorfisme
* Array atau pengelolaan data
* Searching
* Sorting
* MVC atau Model View Controller
* Koneksi database
* Java GUI/Web menggunakan Spring Boot

## Anggota Kelompok
*Bahtiar
*Ellyka
*Aghnia
*Ratriska
*Gigih
*Farhan
*Deny

## Repository
Link repository:
```txt
https://github.com/Bersama-PBO-Membangun-Website/project_pbo
```
