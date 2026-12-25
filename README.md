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
<img width="1280" height="766" alt="image" src="https://github.com/user-attachments/assets/cfbced52-985c-454e-90f4-26ab120bf62c" />
<img width="1277" height="453" alt="image" src="https://github.com/user-attachments/assets/2acde557-71f0-4b09-8a74-ceb1d9292007" />
<img width="1280" height="86" alt="image" src="https://github.com/user-attachments/assets/661f3228-49cf-45ef-9dca-b1601a5df598" />

Gambar di atas menampilkan hasil 36 kombinasi pengujian (2 algoritma × 6 ukuran input × 3 skenario) dari fitur Jalankan Semua, lengkap dengan jumlah perbandingan dan waktu eksekusi dalam milidetik (ms).

### 2. Halaman Hasil Sorting
<img width="2559" height="1528" alt="image" src="https://github.com/user-attachments/assets/4524d6f4-dce8-4032-a413-3fc0b8986e19" />
Tampilan daftar 16.327 game valid yang sudah diurutkan berdasarkan tahun rilis dari yang paling lama (1980) ke terbaru memakai Quick Sort.

### 3. Grafik Running Time (Skala Logaritmik)
<img width="1094" height="475" alt="image" src="https://github.com/user-attachments/assets/526e2468-47f4-4c98-969f-bf02db710fd6" />
Grafik ini memakai data yang sama dengan sumbu waktu berskala logaritmik, sehingga nilai-nilai kecil lebih mudah dibedakan. Jarak vertikal antargaris menunjukkan rasio waktu. Pada Selection Sort, average case dan worst case hampir sama, sedangkan best case konsisten lebih rendah. Pada Quick Sort, worst case terpisah jauh dari best case dan average case, dan jaraknya makin lebar seiring bertambahnya ukuran input.

### 2. Grafik Running Time (Skala Linear)
<img width="1078" height="478" alt="image" src="https://github.com/user-attachments/assets/6547d71c-9937-437d-9f69-7aa2fabcc9bd" />
Grafik ini menunjukkan running time (ms) terhadap ukuran input. Pada Selection Sort, average case dan worst case hampir berimpit dan melengkung naik hingga sekitar 0,4 ms pada n = 1000, sesuai dengan O(n²). Best case juga naik, tetapi lebih rendah (0,162 ms). Pada Quick Sort, best case dan average case tumbuh landai (0,013 ms dan 0,020 ms), sesuai dengan O(n log n). Worst case naik tajam hingga 0,213 ms karena pivot awal pada data terurut menghasilkan partisi yang tidak seimbang, yaitu O(n²).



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
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,002 | 0,001 | 4.950 | 838 |
| 300 | 0,013 | 0,004 | 44.850 | 3.070 |
| 400 | 0,027 | 0,007 | 79.800 | 4.270 |
| 600 | 0,057 | 0,009 | 179.700 | 6.788 |
| 800 | 0,086 | 0,012 | 319.600 | 9.414 |
| 1000 | 0,162 | 0,013 | 499.500 | 12.093 |


### 2. Average Case
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,005 | 0,002 | 4.950 | 977 |
| 300 | 0,037 | 0,007 | 44.850 | 3.269 |
| 400 | 0,067 | 0,007 | 79.800 | 4.888 |
| 600 | 0,141 | 0,010 | 179.700 | 7.727 |
| 800 | 0,249 | 0,014 | 319.600 | 9.856 |
| 1000 | 0,390 | 0,020 | 499.500 | 14.848 |


### 3. Worst Case
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,004 | 0,002 | 4.950 | 4.950 |
| 300 | 0,041 | 0,017 | 44.850 | 44.850 |
| 400 | 0,069 | 0,028 | 79.800 | 79.800 |
| 600 | 0,139 | 0,062 | 179.700 | 179.700 |
| 800 | 0,236 | 0,122 | 319.600 | 319.600 |
| 1000 | 0,401 | 0,213 | 499.500 | 499.500 |

   
## G. Grafik Perbandingan Running Time

Grafik berikut dibuat dari data pada tabel bagian F. Ketiga panel memakai skala sumbu yang sama agar bisa dibandingkan langsung.

![Perbandingan running time Selection Sort dan Quick Sort](Screenshots/grafik-running-time.png)

- **Best Case:** kurva Selection Sort melengkung naik, sedangkan Quick Sort hampir rata di dasar grafik.
- **Average Case:** selisih kedua algoritma paling besar. Pada n = 1000, Selection Sort butuh 0,390 ms dan Quick Sort 0,020 ms.
- **Worst Case:** kedua kurva melengkung naik karena sama-sama O(n²), tetapi Quick Sort tetap lebih rendah.

## H. Analisis Perbandingan Kedua Algoritma

### 1. Kompleksitas Teoritis
| Algoritma | Best Case | Average Case | Worst Case | Ruang Tambahan |
|---|---|---|---|---|
| Selection Sort (iteratif) | O(n²) | O(n²) | O(n²) | O(1) |
| Quick Sort (rekursif) | O(n log n) | O(n log n) | O(n²) | rata-rata O(log n), terburuk O(n) |

### 2. Perbandingan pada n = 1000
| Skenario | Rasio perbandingan (Selection : Quick) | Rasio waktu (Selection : Quick) |
|---|---:|---:|
| Best Case | 41,3 : 1 | 12,5 : 1 |
| Average Case | 33,6 : 1 | 19,5 : 1 |
| Worst Case | 1 : 1 | 1,9 : 1 |

### 3. Kesesuaian dengan Teori
Saat n naik 10 kali (100 ke 1000), jumlah perbandingan Selection Sort naik sekitar 101 kali, sesuai dengan pertumbuhan kuadratik. Jumlah perbandingan Quick Sort naik 14,4 kali pada Best Case dan 15,2 kali pada Average Case, dekat dengan perkiraan n log n yaitu 15 kali. Pada Worst Case, Quick Sort naik 101 kali sehingga berperilaku kuadratik.

Jumlah perbandingan Selection Sort selalu n(n − 1)/2, apa pun urutan datanya. Waktu eksekusinya tetap berbeda antarskenario karena waktu juga dipengaruhi operasi selain perbandingan dan cara CPU memprosesnya. Faktor tersebut tidak diukur pada pengujian ini.

Pada Worst Case, kedua algoritma melakukan jumlah perbandingan yang sama, tetapi Quick Sort lebih cepat. Hal ini menunjukkan bahwa notasi Big-O menggambarkan laju pertumbuhan, bukan waktu pasti.

Keterbatasan pengujian: ukuran input hanya sampai 1000 sehingga sebagian waktu sangat kecil (mendekati 0,001 ms) dan rentan terhadap gangguan pengukuran. Karena itu, jumlah perbandingan menjadi indikator yang lebih stabil daripada running time.

## I. Mini ADR

### ADR-001: Memilih Quick Sort pivot tengah untuk pengurutan game berdasarkan tahun rilis

**Status:** Diterima

**Konteks**
Dashboard publisher perlu mengurutkan daftar game berdasarkan tahun rilis. Dataset berisi 16.327 game valid dengan banyak tahun yang sama.

**Keputusan**
Quick Sort dengan partisi Hoare dan pivot elemen tengah menjadi pilihan utama. Selection Sort tetap disediakan sebagai pembanding. Keduanya diakses lewat interface `SortingStrategy`.

**Alternatif yang dipertimbangkan**
- **Selection Sort:** sederhana dan hemat memori, tetapi selalu O(n²). Untuk 16.327 data dibutuhkan 133.277.301 perbandingan.
- **Quick Sort pivot elemen pertama:** menurun menjadi O(n²) pada data yang sudah terurut.

**Konsekuensi**
- Positif: pengurutan jauh lebih cepat pada data berukuran besar, termasuk pada data yang sudah terurut naik atau turun.
- Negatif: butuh ruang *recursion stack*, dan secara teori tetap bisa O(n²) pada susunan data tertentu.
- Negatif: Quick Sort tidak stabil, sehingga urutan game dengan tahun rilis yang sama bisa berubah dari urutan aslinya.

## J. Referensi

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.
2. Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.
3. Hoare, C. A. R. (1962). Quicksort. *The Computer Journal*, 5(1), 10–16.
4. Nygard, M. (2011). *Documenting Architecture Decisions*. https://cognitect.com/blog/2011/11/15/documenting-architecture-decisions
5. GregorySmith. *Video Game Sales* [Dataset]. Kaggle. https://www.kaggle.com/datasets/gregorut/videogamesales
6. JFreeChart. https://www.jfree.org/jfreechart/
7. Apache Commons CSV. https://commons.apache.org/proper/commons-csv/
