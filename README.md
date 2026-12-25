# Fitur Urutkan Game berdasarkan Tahun rilis (dashboard internal publisher game)

Anggota: 
1. Muhammad Zaidaan Ammirudin - 103022500022
2. Muhammad Davino Syaumi Rako - 103022530028

## A. Deskripsi Studi Kasus dan Struktur Project

Studi kasus ini membahas mengenai fitur pengurutan(sorting) daftar game berdasarkan tahun rilis pada dashboard publisher game yang bertujuan agar publisher dapat mengetahui dan melakukan analisis terhadap tren penjualan game dari waktu ke waktu dengan menggunakan algoritma Selection Sort dan Quick Sort dengan konsep Strategy Pattern agar kedua algoritma dapat ditukar tanpa perlu mengubah kode pemanggilnya.

Sturktur Project:

```struktur Project
Muhammad-Davino_Muhammad-Zaidaan_SE-49-04_Fitur-Urutkan-Game-berdasarkan-Tahun-rilis-/
├── data/
│   └── vgsales.csv
├── Screenshots/                      # Dokumentasi tampilan & grafik aplikasi
├── src/
│   └── main/java/com/videogamesales/
│       ├── model/
│       │   ├── BenchmarkResult.java  # Model hasil benchmark
│       │   └── Game.java             # Model entitas game
│       ├── service/
│       │   ├── BenchmarkService.java # Orkestrasi skenario, warm-up, & timing
│       │   ├── CSVReader.java        # Pembaca & filter file CSV
│       │   └── GameService.java      # Loader dataset & tampilan konsol
│       ├── sorting/
│       │   ├── QuickSort.java        # Quick Sort (Hoare + middle pivot)
│       │   ├── SelectionSort.java    # Selection Sort
│       │   └── SortingStrategy.java  # Interface Strategy Pattern
│       └── ui/
│           ├── MainFrame.java        # Window utama, Dashboard, tabel & grafik
│           └── SortedDataPanel.java  # Halaman daftar game terurut
├── .gitignore
├── pom.xml
└── README.md
```

## B. Deskripsi dua algoritma pilihan

Untuk mengurutkan daftar game berdasarkan tahun rilisnya, studi kasus ini menerapkan dua algoritma iteratif dan rekursif yaitu: 
1. Selection sort (iteratif) menggunakan nested loop untuk membagi array menjadi yang terurut dan belum terurut. Algoritma bekerja dengan mencari game yang memiliki tahun rilis paling kecil dari semua data yang belum diurutkan, lalu menukar posisi game tersebut ke posisi paling depan dari bagian yang belum terurut (indeks `i`). Pada implementasinya, penghitung perbandingan (`comparisonCount`) bertambah 1 pada setiap iterasi perulangan dalam tanpa berhenti lebih awal, sehingga jumlahnya selalu $\frac{n(n - 1)}{2}$ dengan kompleksitas waktu $O(n^2)$ di semua skenario (*Best*, *Average*, dan *Worst Case*) serta ruang tambahan $O(1)$.

2. Quick sort (rekursif) bekerja dengan cara memecah data menjadi bagian yang lebih kecil memakai fungsi yang memanggil quick sort itu sendiri. Algoritma ini memakai skema partisi Hoare yang mengambil tahun rilis di indeks tengah (`middle = low + (high - low) / 2`) sebagai pivot, kemudian memindahkan tahun yang lebih kecil ke kiri dan yang lebih besar ke kanan. Penghitung perbandingan (`comparisonCount`) bertambah 1 setiap kali pointer `i` dan `j` membandingkan tahun rilis terhadap pivot dengan perbandingan ketat (`<` dan `>`), sehingga tetap aman menghadapi banyak game dengan tahun rilis yang sama. Setelah dibagi, kedua sisi diurutkan lagi dengan cara yang sama sampai semuanya terurut. Pemilihan pivot tengah membantu pembagian tetap seimbang pada data yang sudah terurut naik maupun turun, dengan kompleksitas waktu $O(n \log n)$ pada *Best* dan *Average Case* (secara teori $O(n^2)$ pada *Worst Case*) serta ruang tambahan rata-rata $O(\log n)$ untuk *recursion stack* (terburuk $O(n)$).

Kedua algoritma tersebut dihubungkan melalui interface `SortingStrategy` yang memiliki dua method utama, yaitu `sort(Game[] games)` untuk menjalankan proses pengurutan dan `getComparisonCount()` untuk mengambil jumlah perbandingan yang terjadi. Karena `SelectionSort` dan `QuickSort` sama-sama mengimplementasikan `SortingStrategy`, kelas pemanggil seperti `BenchmarkService` dan `SortedDataPanel` dapat memilih maupun menukar algoritma secara dinamis saat program berjalan tanpa perlu mengubah alur pengujian atau tampilan tabelnya.

## C. Metode Pengujian 

Sampel pengujian diambil dari dataset kaggle.com/datasets/gregorut/videogamesales dengan ukuran input n = 100 - 1000 yang dibagi menjadi 6 variasi ukuran data, yaitu 100, 300, 400, 600, 800, dan 1000 data valid. Sebelum dilakukan pengujian, baris kosong serta data dengan nilai `year` yang kosong, tidak valid, atau bernilai kurang dari sama dengan 0 dibuang terlebih dulu, lalu nilai tahun yang berbentuk desimal diubah ke bilangan bulat. Setiap ukuran sampel diambil dari data valid pertama pada dataset asli dan diberikan dengan susunan yang sama persis kepada Selection Sort dan Quick Sort agar hasil perbandingan performa keduanya adil.

Pengujian dilakukan dengan tiga kondisi yaitu best case, average case, dan worst case. Pada skenario best case, data disusun terurut naik berdasarkan tahunnya (pivot tengah pada Quick Sort membuat pembagian partisi sisi kiri dan kanan seimbang). Pada average case, data disusun secara acak memakai `Random(42)` untuk menggambarkan kondisi normal sekaligus memastikan kedua algoritma mendapat urutan acak yang sama. Pada skenario worst case, data disusun terurut turun berdasarkan tahunnya. Di kode program, Quick Sort tetap memakai pivot tengah dan membagi data dengan dua pointer dari kiri dan kanan (bukan pivot elemen awal atau akhir), sehingga pembagian partisinya tetap cenderung seimbang dan tidak sampai melambat drastis seperti worst case teori. Sebelum diukur, program menjalankan warm-up minimal 5 kali dan minimal 500 ms supaya hasilnya lebih stabil. Waktu eksekusi diukur sebanyak 11 kali khusus pada proses pengurutan saja (data disalin dulu sebelum timer jalan) dalam satuan milidetik (ms) menggunakan `System.nanoTime()`, lalu yang diambil adalah nilai mediannya beserta jumlah perbandingannya. Seluruh hasilnya kemudian dirangkum dalam tabel dan grafik.

## D. Screenshot tampilan Aplikasi
### 1. Tabel Hasil Pengujian
<img width="1280" height="764" alt="image" src="https://github.com/user-attachments/assets/39635fb2-5c20-4269-8e11-3c237242e590" />
<img width="1280" height="447" alt="image" src="https://github.com/user-attachments/assets/fec164c8-71d2-4132-9a1c-4e6361a9ba9f" />

Gambar di atas menampilkan hasil 30 kombinasi pengujian (2 algoritma × 5 ukuran input × 3 skenario) dari fitur Jalankan Semua, lengkap dengan jumlah perbandingan dan waktu eksekusi dalam milidetik (ms).

### 2. Halaman Hasil Sorting
<img width="2559" height="1528" alt="image" src="https://github.com/user-attachments/assets/4524d6f4-dce8-4032-a413-3fc0b8986e19" />
Tampilan daftar 16.327 game valid yang sudah diurutkan berdasarkan tahun rilis dari yang paling lama (1980) ke terbaru memakai Quick Sort.

### 3. Grafik Running Time (Skala Logaritmik)
<img width="1280" height="764" alt="image" src="https://github.com/user-attachments/assets/5e268db5-3901-4e9a-9f88-a1b7ccc2a8c1" />
Grafik yang sama dengan opsi Skala logaritmik dicentang. Mode ini memperjelas perbedaan waktu pada ukuran input kecil yang pada skala linear tampak berdekatan di dekat nol. Pada kedua algoritma, best case selalu menjadi yang tercepat.

### 2. Grafik Running Time (Skala Linear)
<img width="1280" height="764" alt="image" src="https://github.com/user-attachments/assets/038abf1d-21e7-4d2a-bd80-2918ad7e8013" />

Grafik running time Selection Sort (kiri) dan Quick Sort (kanan) untuk ukuran input 100 sampai 1.000. Pada n = 1.000, Selection Sort membutuhkan sekitar 0,6–0,7 ms pada average dan worst case, sedangkan Quick Sort hanya sekitar 0,03 ms. Skala sumbu Y kedua grafik berbeda, sehingga kedua algoritma dibandingkan dari angkanya, bukan dari tinggi garisnya.


## E. Cara Menjalankan Aplikasi (run)

* **Dibuat dengan:** Java 17 (Swing), Maven, JFreeChart 1.5.5, dan Apache Commons CSV 1.11.0.
* **Yang perlu disiapkan:** JDK 17+, Maven, dan file dataset `data/vgsales.csv`.
  
1. **Ambil Project dari GitHub**
  - **Clone repo:**
     ```bash
     git clone [https://github.com/Zaidaan31/Muhammad-Davino_Muhammad-Zaidaan_SE-49-04_Fitur-Urutkan-Game-berdasarkan-Tahun-rilis-.git](https://github.com/Zaidaan31/Muhammad-Davino_Muhammad-Zaidaan_SE-49-04_Fitur-Urutkan-Game-berdasarkan-Tahun-rilis-.git)
     cd Muhammad-Davino_Muhammad-Zaidaan_SE-49-04_Fitur-Urutkan-Game-berdasarkan-Tahun-rilis-
     ```
   - **Download ZIP:** klik tombol **Code** → **Download ZIP** di halaman repo, lalu ekstrak foldernya.

2. **Download library dan compile:**
   ```bash
   mvn compile
   ```

3. **Jalankan aplikasinya:**
   Buka folder project di IDE, lalu jalankan `main` dari folder utama project agar `data/vgsales.csv` terbaca.

4. **Menjalankan benchmark:**
   Di menu **Dashboard**, pilih algoritma, ukuran input, dan skenario, lalu klik **Jalankan Pengujian** untuk sekali uji atau **Jalankan Semua** untuk langsung menjalankan 30 kombinasi. Prosesnya diurus oleh `BenchmarkService.java`, dan hasilnya tampil di tab **Tabel Hasil** serta **Grafik Running Time** (ada opsi centang **Skala logaritmik**). Daftar game yang sudah diurutkan bisa dilihat di menu **Hasil Sorting**.


## F. Hasil dan Tabel Running Time
### 1. Best Case
Data disusun terurut naik berdasarkan tahun rilis.

| Ukuran Input (n) | Perbandingan Selection Sort | Waktu Selection Sort (ms) | Perbandingan Quick Sort | Waktu Quick Sort (ms) |
|---:|---:|---:|---:|---:|
| 100 | 4.950 | 0,002 | 838 | 0,001 |
| 300 | 44.850 | 0,018 | 3.070 | 0,004 |
| 400 | 79.800 | 0,025 | 4.270 | 0,005 |
| 600 | 179.700 | 0,061 | 6.788 | 0,009 |
| 800 | 319.600 | 0,096 | 9.414 | 0,014 |
| 1.000 | 499.500 | 0,163 | 12.093 | 0,013 |

### 2. Average Case
Data disusun secara acak.

| Ukuran Input (n) | Perbandingan Selection Sort | Waktu Selection Sort (ms) | Perbandingan Quick Sort | Waktu Quick Sort (ms) |
|---:|---:|---:|---:|---:|
| 100 | 4.950 | 0,005 | 977 | 0,001 |
| 300 | 44.850 | 0,032 | 3.269 | 0,004 |
| 400 | 79.800 | 0,061 | 4.888 | 0,007 |
| 600 | 179.700 | 0,155 | 7.727 | 0,011 |
| 800 | 319.600 | 0,267 | 9.856 | 0,022 |
| 1.000 | 499.500 | 0,693 | 14.848 | 0,030 |

### 3. Worst Case
Data disusun terurut turun berdasarkan tahun rilis.

| Ukuran Input (n) | Perbandingan Selection Sort | Waktu Selection Sort (ms) | Perbandingan Quick Sort | Waktu Quick Sort (ms) |
|---:|---:|---:|---:|---:|
| 100 | 4.950 | 0,006 | 840 | 0,002 |
| 300 | 44.850 | 0,051 | 3.069 | 0,006 |
| 400 | 79.800 | 0,098 | 4.263 | 0,010 |
| 600 | 179.700 | 0,203 | 6.788 | 0,014 |
| 800 | 319.600 | 0,365 | 9.401 | 0,020 |
| 1.000 | 499.500 | 0,567 | 12.086 | 0,035 |

   
## G. Grafik Perbandingan Running Time

## H.  Analisis Perbandingan Kedua Algoritma

