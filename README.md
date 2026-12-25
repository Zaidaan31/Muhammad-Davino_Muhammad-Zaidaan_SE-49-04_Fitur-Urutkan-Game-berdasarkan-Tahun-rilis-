# Fitur Urutkan Game berdasarkan Tahun rilis (dashboard internal publisher game)

Anggota: 
1. Muhammad Zaidaan Ammirudin - 103022500022
2. Muhammad Davino Syaumi Rako - 103022530028
   
Kelas : SE 49 04

Dosen Pengampu: MOCH NURUL INDRA AL FAUZAN, S.Kom., M.Eng. (OCH)

## A. Deskripsi Studi Kasus dan Struktur Project

Studi kasus ini membahas mengenai fitur pengurutan(sorting) daftar game berdasarkan tahun rilis pada dashboard publisher game yang bertujuan agar publisher dapat mengetahui dan melakukan analisis terhadap tren penjualan game dari waktu ke waktu dengan menggunakan algoritma Selection Sort dan Quick Sort dengan konsep Strategy Pattern agar kedua algoritma dapat ditukar tanpa perlu mengubah kode pemanggilnya.

Sturktur Project:
```Struktur Project
Muhammad-Davino_Muhammad-Zaidaan_SE-49-04_Fitur-Urutkan-Game-berdasarkan-Tahun-rilis-/
├── data/
│   └── vgsales.csv
├── Screenshots/                       # Dokumentasi tampilan & grafik aplikasi
├── src/
│   └── main/java/com/videogamesales/
│       ├── model/
│       │   ├── BenchmarkResult.java   # Model hasil benchmark
│       │   └── Game.java              # Model entitas game
│       ├── service/
│       │   ├── BenchmarkService.java  # Orkestrasi skenario, warm-up, & timing
│       │   ├── CSVReader.java         # Pembaca & filter file CSV
│       │   └── GameService.java       # Loader dataset & tampilan konsol
│       ├── sorting/
│       │   ├── QuickSort.java         # Quick Sort (Hoare pivot tengah & mode pivot awal)
│       │   ├── SelectionSort.java     # Selection Sort
│       │   └── SortingStrategy.java   # Interface Strategy Pattern
│       ├── ui/
│       │   ├── MainFrame.java         # Window utama, Dashboard, tabel & grafik
│       │   └── SortedDataPanel.java   # Halaman daftar game terurut
│       └── Main.java                  # Entry point aplikasi Swing
├── .gitignore
├── pom.xml
└── README.md
```
## B. Deskripsi dua algoritma pilihan

Untuk mengurutkan daftar game berdasarkan tahun rilisnya, studi kasus ini menerapkan dua algoritma iteratif dan rekursif yaitu: 
1. Selection sort (iteratif) menggunakan nested loop untuk membagi array menjadi yang terurut dan belum terurut. Algoritma bekerja dengan mencari game yang memiliki tahun rilis paling kecil dari semua data yang belum diurutkan, lalu menukar posisi game tersebut ke posisi paling depan dari bagian yang belum terurut (indeks `i`). Pada implementasinya, penghitung perbandingan (`comparisonCount`) bertambah 1 pada setiap iterasi perulangan dalam tanpa berhenti lebih awal, sehingga jumlahnya selalu $\frac{n(n - 1)}{2}$ dengan kompleksitas waktu $O(n^2)$ di semua skenario (*Best*, *Average*, dan *Worst Case*) serta ruang tambahan $O(1)$.

2. Quick sort (rekursif) bekerja dengan cara memecah data menjadi bagian yang lebih kecil memakai fungsi yang memanggil quick sort itu sendiri. Algoritma ini memakai skema partisi Hoare yang mengambil tahun rilis di indeks tengah (`middle = low + (high - low) / 2`) sebagai pivot, kemudian memindahkan tahun yang lebih kecil ke kiri dan yang lebih besar ke kanan. Penghitung perbandingan (`comparisonCount`) bertambah 1 setiap kali pointer `i` dan `j` membandingkan tahun rilis terhadap pivot dengan perbandingan ketat (`<` dan `>`), sehingga tetap aman menghadapi banyak game dengan tahun rilis yang sama. Setelah dibagi, kedua sisi diurutkan lagi dengan cara yang sama sampai semuanya terurut. Pemilihan pivot tengah membantu pembagian tetap seimbang pada data yang sudah terurut naik maupun turun, dengan kompleksitas waktu $O(n \log n)$ pada *Best* dan *Average Case* (secara teori $O(n^2)$ pada *Worst Case*) serta ruang tambahan rata-rata $O(\log n)$ untuk *recursion stack* (terburuk $O(n)$).

Kedua algoritma tersebut dihubungkan melalui interface `SortingStrategy` yang memiliki dua method utama, yaitu `sort(Game[] games)` untuk menjalankan proses pengurutan dan `getComparisonCount()` untuk mengambil jumlah perbandingan yang terjadi. Karena `SelectionSort` dan `QuickSort` sama-sama mengimplementasikan `SortingStrategy`, kelas pemanggil seperti `BenchmarkService` dan `SortedDataPanel` dapat memilih maupun menukar algoritma secara dinamis saat program berjalan tanpa perlu mengubah alur pengujian atau tampilan tabelnya.

Khusus skenario *Worst Case*, dipakai varian **pivot elemen pertama** (`new QuickSort(true)`). Varian ini memindahkan elemen yang lebih kecil dari pivot ke sisi kiri, lalu menempatkan pivot di batas pembagiannya. Pada data yang sudah terurut naik, pivot selalu menjadi nilai terkecil sehingga partisinya sangat tidak seimbang dan jumlah perbandingannya $\frac{n(n - 1)}{2}$. Rekursi hanya dilakukan pada partisi yang lebih kecil, sehingga kedalaman recursion stack varian ini paling besar $O(\log n)$.

## C. Metode Pengujian 

Sampel pengujian diambil dari dataset kaggle.com/datasets/gregorut/videogamesales dengan ukuran input n = 100 - 1000 yang dibagi menjadi 6 variasi ukuran data, yaitu 100, 300, 400, 600, 800, dan 1000 data valid. Sebelum dilakukan pengujian, baris kosong serta data dengan nilai `year` yang kosong, tidak valid, atau bernilai kurang dari sama dengan 0 dibuang terlebih dulu, lalu nilai tahun yang berbentuk desimal diubah ke bilangan bulat. Setiap ukuran sampel diambil dari data valid pertama pada dataset asli dan diberikan dengan susunan yang sama persis kepada Selection Sort dan Quick Sort agar hasil perbandingan performa keduanya adil.

Pengujian dilakukan dengan tiga kondisi:

| Skenario | Susunan data | Pivot Quick Sort |
|---|---|---|
| Best Case | Terurut naik berdasarkan tahun | Tengah |
| Average Case | Acak dengan `Random(42)` | Tengah |
| Worst Case | Terurut naik berdasarkan tahun | Elemen pertama |

Selection Sort menerima data yang sama persis dengan Quick Sort pada setiap skenario. Karena itu, data Selection Sort pada *Best Case* dan *Worst Case* identik. Label *Best*, *Average*, dan *Worst* mengikuti kondisi Quick Sort, sebab jumlah perbandingan Selection Sort tidak bergantung pada susunan data.

Sebelum diukur, program menjalankan *warm-up* minimal 5 kali dan minimal 500 ms. Waktu eksekusi diukur 11 kali hanya pada proses pengurutan (data disalin sebelum timer berjalan) menggunakan `System.nanoTime()`, lalu diambil nilai mediannya dalam milidetik (ms) beserta jumlah perbandingannya.

## D. Screenshot tampilan Aplikasi
## Tampilan Utama Apliksi
<img width="1280" height="763" alt="image" src="https://github.com/user-attachments/assets/d85b1b9b-f9f7-42c1-8b34-1f0dfc0f3e66" />

### 1. Tabel Hasil Pengujian
<img width="2071" height="805" alt="image" src="https://github.com/user-attachments/assets/238a48a1-af5f-420b-9e5c-e86f38f2a594" />
<img width="2140" height="949" alt="image" src="https://github.com/user-attachments/assets/b10c2596-1602-4aa5-a2c8-435ff34330db" />
<img width="2148" height="948" alt="image" src="https://github.com/user-attachments/assets/cb6632d4-14f1-4de4-a312-2ba0a2e4ad0b" />
<img width="2140" height="118" alt="image" src="https://github.com/user-attachments/assets/fcce1d6b-1d1a-4b7e-bd3d-3d454919bbde" />
Gambar di atas menampilkan hasil 36 kombinasi pengujian (2 algoritma × 6 ukuran input × 3 skenario) dari fitur Jalankan Semua, lengkap dengan jumlah perbandingan dan waktu eksekusi dalam milidetik (ms).

### 2. Halaman Hasil Sorting
<img width="2559" height="1525" alt="image" src="https://github.com/user-attachments/assets/783194d8-5744-4a26-9c84-698d1223c08b" />
<img width="2559" height="1525" alt="image" src="https://github.com/user-attachments/assets/d63803af-943f-4b21-a543-a7546e026f8c" />
Kedua gambar menampilkan 16.327 game valid yang diurutkan dari tahun terlama ke terbaru dengan Selection Sort dan Quick Sort. Pengelompokan tahunnya sama (baris 1–9 tahun 1980, mulai baris 10 tahun 1981), tetapi urutan game di tahun yang sama berbeda karena keduanya bersifat tidak stabil.

### 3. Grafik Running Time (Skala Linear)
<img width="2182" height="972" alt="image" src="https://github.com/user-attachments/assets/337f915c-b8ee-4626-a9f7-85dba9415e5c" />
Grafik ini menunjukkan running time terhadap ukuran input. Selection Sort naik melengkung sesuai O(n²), dengan best case paling rendah. Pada Quick Sort, best case dan average case tumbuh landai, sedangkan worst case naik tajam karena pivot awal pada data terurut membuat partisi tidak seimbang.

### 4. Grafik Running Time (Skala Logaritmik)
<img width="2187" height="997" alt="image" src="https://github.com/user-attachments/assets/69f40262-fcda-4e74-b7ea-9461aa2b65f1" />
Grafik ini memakai data yang sama dengan sumbu waktu logaritmik, sehingga nilai kecil lebih mudah dibedakan. Jarak vertikal antargaris menunjukkan rasio waktu. Pada Quick Sort, worst case terpisah jauh dari dua skenario lainnya, dan jaraknya cenderung melebar saat ukuran input bertambah.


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
   Di menu **Dashboard**, pilih algoritma, ukuran input, dan skenario, lalu klik **Jalankan Pengujian** untuk sekali uji atau **Jalankan Semua** untuk langsung menjalankan 36 kombinasi. Prosesnya diurus oleh `BenchmarkService.java`, dan hasilnya tampil di tab **Tabel Hasil** serta **Grafik Running Time** (ada opsi centang **Skala logaritmik**). Daftar game yang sudah diurutkan bisa dilihat di menu **Hasil Sorting**.


## F. Hasil dan Tabel Running Time
### 1. Best Case
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,002 | 0,001 | 4.950 | 838 |
| 300 | 0,017 | 0,004 | 44.850 | 3.070 |
| 400 | 0,028 | 0,005 | 79.800 | 4.270 |
| 600 | 0,046 | 0,007 | 179.700 | 6.788 |
| 800 | 0,086 | 0,011 | 319.600 | 9.414 |
| 1000 | 0,147 | 0,015 | 499.500 | 12.093 |

### 2. Average Case
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,005 | 0,001 | 4.950 | 977 |
| 300 | 0,034 | 0,004 | 44.850 | 3.269 |
| 400 | 0,065 | 0,006 | 79.800 | 4.888 |
| 600 | 0,199 | 0,008 | 179.700 | 7.727 |
| 800 | 0,208 | 0,014 | 319.600 | 9.856 |
| 1000 | 0,372 | 0,018 | 499.500 | 14.848 |

### 3. Worst Case
| n | Selection Sort (ms) | Quick Sort (ms) | Perbandingan Selection | Perbandingan Quick |
|---:|---:|---:|---:|---:|
| 100 | 0,004 | 0,002 | 4.950 | 4.950 |
| 300 | 0,029 | 0,014 | 44.850 | 44.850 |
| 400 | 0,055 | 0,025 | 79.800 | 79.800 |
| 600 | 0,119 | 0,049 | 179.700 | 179.700 |
| 800 | 0,226 | 0,110 | 319.600 | 319.600 |
| 1000 | 0,345 | 0,162 | 499.500 | 499.500 |

   
## G. Grafik Perbandingan Running Time

Grafik berikut dibuat dari data pada tabel bagian F. Ketiga panel memakai skala sumbu yang sama agar bisa dibandingkan langsung.

<img width="946" height="283" alt="image" src="https://github.com/user-attachments/assets/90348624-3120-4195-9d4f-c5a512e6cf24" />

- **Best Case:** kurva Selection Sort melengkung naik, sedangkan Quick Sort hampir rata di dasar grafik.
- **Average Case:** selisih kedua algoritma paling besar. Pada n = 1000, Selection Sort butuh 0,372 ms dan Quick Sort 0,018 ms.
- **Worst Case:** kedua kurva melengkung naik karena sama-sama O(n²), tetapi Quick Sort tetap lebih rendah.

## H. Analisis Perbandingan Kedua Algoritma

### 1. Kompleksitas Teoritis
| Algoritma | Best Case | Average Case | Worst Case | Ruang Tambahan |
|---|---|---|---|---|
| Selection Sort (iteratif) | O(n²) | O(n²) | O(n²) | O(1) |
| Quick Sort (rekursif) | O(n log n) | O(n log n) | O(n²) | pivot tengah: rata-rata O(log n), terburuk O(n); pivot awal: O(log n) |

### 2. Perbandingan pada n = 1000
| Skenario | Rasio perbandingan (Selection : Quick) | Rasio waktu (Selection : Quick) |
|---|---:|---:|
| Best Case | 41,3 : 1 | 9,8 : 1 |
| Average Case | 33,6 : 1 | 20,7 : 1 |
| Worst Case | 1 : 1 | 2,1 : 1 |

### 3. Kesesuaian dengan Teori
Saat n naik 10 kali (100 ke 1000), jumlah perbandingan Selection Sort naik sekitar 101 kali, sesuai dengan pertumbuhan kuadratik. Jumlah perbandingan Quick Sort naik 14,4 kali pada Best Case dan 15,2 kali pada Average Case, dekat dengan perkiraan n log n yaitu 15 kali. Pada Worst Case, Quick Sort naik 101 kali sehingga berperilaku kuadratik.

Jumlah perbandingan Selection Sort selalu n(n − 1)/2, apa pun urutan datanya. Data *Best Case* dan *Worst Case* untuk Selection Sort identik, tetapi waktunya berbeda (0,147 ms dan 0,345 ms pada n = 1000). Perbedaan ini diduga berasal dari optimasi JIT pada JVM: *Best Case* dijalankan lebih dulu, sebelum kode pengurutan pernah memproses data acak. Setelah *Average Case*, kode hasil kompilasi JIT dapat berubah. Jadi selisih tersebut bukan disebabkan oleh susunan data.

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

**Mengapa Quick Sort lebih dipilih di produksi meski keduanya punya kasus $O(n^2)$?**
Rata-rata Quick Sort berjalan di $O(n \log n)$, ramah terhadap *cache* CPU, dan kasus $O(n^2)$-nya bisa dicegah dengan pemilihan pivot yang tepat. Sebaliknya, kompleksitas $O(n^2)$ pada Selection Sort selalu terjadi di semua skenario.

**Strategi menghindari worst case Quick Sort:**
- **Pivot tengah (*middle pivot*):** default di `QuickSort.java`, menjaga partisi seimbang pada data terurut naik/turun.
- **Pivot acak (*random pivot*):** memilih pivot secara acak agar pola input tertentu tidak terus memicu partisi timpang.
- ***Median-of-three*:** mengambil nilai tengah dari elemen awal, tengah, dan akhir.
- **Partisi Hoare / *3-way partition*:** efektif menghadapi banyak tahun rilis yang sama.
- **Pendekatan hybrid (*Introsort*):** beralih ke Heap Sort jika rekursi terlalu dalam dan memakai Insertion Sort untuk subarray kecil.
```

## J. Referensi

1. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.
2. Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.
3. Hoare, C. A. R. (1962). Quicksort. *The Computer Journal*, 5(1), 10–16.
4. Nygard, M. (2011). *Documenting Architecture Decisions*. https://cognitect.com/blog/2011/11/15/documenting-architecture-decisions
5. GregorySmith. *Video Game Sales* [Dataset]. Kaggle. https://www.kaggle.com/datasets/gregorut/videogamesales
6. JFreeChart. https://www.jfree.org/jfreechart/
7. Apache Commons CSV. https://commons.apache.org/proper/commons-csv/
