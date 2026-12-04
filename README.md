# Kamus Mini (Inggris → Indonesia)

Aplikasi kamus sederhana berbasis GUI Java Swing. Data kosakata disimpan dalam
`java.util.HashMap` sehingga pencarian arti kata berjalan sangat cepat.
Dibuat untuk tugas besar mata kuliah **Struktur Data** (materi HashMap),
Universitas Muhammadiyah Malang.

## Identitas Pembuat

| |                       |
|---|-----------------------|
| Nama | Naufal imam pamungkas |
| NIM | 202510370110028       |
| Kelas | G                     |

> **Catatan:** Tugas ini dikerjakan secara **individu**.

## Fitur

| Fitur | Penjelasan |
|---|---|
| Pencarian kata | Ketik kata Inggris pada kolom **Kata**, klik **Terjemahkan**, arti muncul di kolom **Terjemahan**. |
| 120 kosakata | Kata benda, kata kerja, kata sifat, dan kata keterangan, tanpa duplikat. |
| Tidak peka huruf besar/kecil | "Book", "BOOK", dan "book" menghasilkan hasil yang sama. |
| Abaikan spasi | Spasi di awal/akhir input dibuang otomatis dengan `trim()`. |
| Tombol Enter | Menekan Enter di kolom input sama dengan klik **Terjemahkan**. |
| Tombol Reset | Mengosongkan kolom input dan hasil. |
| Validasi input kosong | Muncul peringatan "Masukkan kata terlebih dahulu". |
| Penanganan exception | Jika kata tidak ada, `KataTidakDitemukanException` dilempar dan peringatan "Kata tidak ada di kamus" tampil lewat `JOptionPane`. |

## Penggunaan HashMap

- **Struktur:** `HashMap<String, String>`, key = kata Inggris (huruf kecil), value = arti Indonesia.
- **put(k, v):** dipanggil saat mengisi data (`kamus.put("book", "buku")`). Jika key sudah ada, value lama diganti.
- **get(k):** dipanggil saat pencarian (`kamus.get("book")` → `"buku"`).
- **Kompleksitas:** rata-rata **O(1)** untuk put/get karena hash function langsung menentukan posisi (index) data, tanpa perlu menelusuri semua kata.
- **Penanganan null:** `get()` mengembalikan `null` jika key tidak ada. Pada program ini, `null` diubah menjadi `KataTidakDitemukanException`, ditangkap dengan `try-catch`, lalu ditampilkan sebagai peringatan di GUI.

## Struktur Folder

```
kamus-mini/
├── src/
│   ├── Main.java                         # entry point
│   ├── KamusGUI.java                     # tampilan dan event handler
│   ├── KamusData.java                    # HashMap dan method cari
│   └── KataTidakDitemukanException.java  # exception khusus
├── screenshots/
├── .gitignore
└── README.md
```

## Cara Menjalankan

Prasyarat: **JDK 17 atau lebih baru**.

```bash
# dari folder kamus-mini
javac -d out src/Main.java src/KamusGUI.java src/KamusData.java src/KataTidakDitemukanException.java
java -cp out Main
```

Atau buka folder `src` di IntelliJ IDEA / NetBeans / VS Code lalu jalankan `Main.java`.

## Screenshot

**Tampilan awal**

![Tampilan awal](screenshots/01-tampilan-awal.png)

**Hasil terjemahan berhasil**

![Hasil terjemahan](screenshots/02-hasil-terjemahan.png)

**Peringatan "Kata tidak ada di kamus"**

![Kata tidak ada](screenshots/03-kata-tidak-ada.png)
