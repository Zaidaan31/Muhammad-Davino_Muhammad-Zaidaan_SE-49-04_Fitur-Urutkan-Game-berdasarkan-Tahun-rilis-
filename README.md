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

## H. Analisis Perbandingan Kedua Algoritma

## I. Mini ADR

## J. Refrensi


