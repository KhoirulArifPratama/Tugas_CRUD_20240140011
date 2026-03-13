# Sistem Manajemen Data KTP (CRUD) – Spring Boot + MySQL

## Deskripsi

Project ini merupakan aplikasi **CRUD (Create, Read, Update, Delete)** untuk mengelola data **Kartu Tanda Penduduk (KTP)** menggunakan **Spring Boot**, **MySQL**, dan **HTML Frontend**.
Aplikasi ini memungkinkan pengguna untuk menambah, melihat, mengubah, dan menghapus data penduduk melalui antarmuka web sederhana.

Project ini dibuat sebagai tugas pada mata kuliah **Deploy Perangkat Lunak / Pengembangan Aplikasi Basis Data**.

---

# Fitur Utama

* Menambahkan data KTP baru
* Menampilkan seluruh data KTP
* Mengedit data KTP
* Menghapus data KTP
* Integrasi dengan database MySQL
* API REST menggunakan Spring Boot
* Frontend sederhana menggunakan HTML

---

# Teknologi yang Digunakan

Backend

* Java
* Spring Boot
* Spring Data JPA
* Maven

Database

* MySQL

Frontend

* HTML
* Bootstrap
* JQuery (AJAX)

Tools

* IntelliJ IDEA Community Edition
* MySQL / XAMPP

---

# Struktur Project

```
src/main/java/com/deploy/ktp

│
├── controller
│      KtpController.java
│
├── dto
│      KtpDTO.java
│
├── entity
│      Ktp.java
│
├── repository
│      KtpRepository.java
│
├── service
│      KtpService.java
│
├── impl
│      KtpServiceImpl.java
│
├── mapper
│      KtpMapper.java
│
└── KtpApplication.java
```

Frontend:

```
src/main/resources/static
    index.html
```

---

# Struktur Database

Database yang digunakan bernama **spring** dengan tabel **ktp**.

```sql
CREATE DATABASE spring;
USE spring;

CREATE TABLE ktp (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nomor_ktp VARCHAR(50) UNIQUE,
    nama_lengkap VARCHAR(100),
    alamat VARCHAR(255),
    tanggal_lahir DATE,
    jenis_kelamin VARCHAR(20)
);
```

---

# Konfigurasi Application Properties

File:

```
src/main/resources/application.properties
```

```
spring.application.name=ktp

spring.datasource.url=jdbc:mysql://localhost:3306/spring
spring.datasource.username=root
spring.datasource.password=arip123

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

server.port=8080
```

---

# Cara Menjalankan Project

### 1. Clone Repository

```
git clone https://github.com/wpiskaa/Tugas_CRUD_20240140024.git
```

---

### 2. Import ke IntelliJ IDEA

1. Buka **IntelliJ IDEA**
2. Klik **Open**
3. Pilih folder project
4. Tunggu Maven melakukan download dependency

---

### 3. Jalankan Database

Pastikan **MySQL atau XAMPP** sudah berjalan.

Buat database:

```
spring
```

---

### 4. Run Spring Boot

Jalankan file:

```
KtpApplication.java
```

---

### 5. Buka Aplikasi

Buka browser:

```
http://localhost:8080
```

atau

```
http://localhost:8080/index.html
```

---

# Endpoint API

| Method | Endpoint  | Fungsi                          |
| ------ | --------- | ------------------------------- |
| GET    | /ktp      | Menampilkan semua data          |
| GET    | /ktp/{id} | Menampilkan data berdasarkan ID |
| POST   | /ktp      | Menambahkan data baru           |
| PUT    | /ktp/{id} | Mengupdate data                 |
| DELETE | /ktp/{id} | Menghapus data                  |

---

# Contoh JSON Data

```
{
  "nomorKtp": "1234567890123456",
  "namaLengkap": "Budi Santoso",
  "alamat": "Yogyakarta",
  "tanggalLahir": "2000-01-10",
  "jenisKelamin": "Laki-laki"
}
```

---

# Author

Nama : Khoirul  Arif Pratama
Project : CRUD KTP Spring Boot
Tahun : 2026

---
