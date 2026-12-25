<<<<<<< HEAD
Judul: Fitur Urutkan Game berdasarkan Tahun rilis (dashboard internal publisher game)
=======
# Fitur Urutkan Game berdasarkan Tahun rilis (dashboard internal publisher game)
>>>>>>> e7d76eb1561c03acdfee7af14af78579a410392c

Anggota: 
1. Muhammad Zaidaan Ammirudin - 103022500022
2. Muhammad Davino Syaumi Rako - 103022530028

<<<<<<< HEAD
A. Deskripsi Studi Kasus

Studi kasus ini membahas mengenai fitur pengurutan(sorting) daftar game berdasarkan tahun rilis pada dashboard publisher game yang bertujuan agar publisher dapat mengetahui dan melakukan analisis terhadap tren penjualan game dari waktu ke waktu. 

B. Deskripsi dua algoritma pilihan
=======
## A. Deskripsi Studi Kasus

Studi kasus ini membahas mengenai fitur pengurutan(sorting) daftar game berdasarkan tahun rilis pada dashboard publisher game yang bertujuan agar publisher dapat mengetahui dan melakukan analisis terhadap tren penjualan game dari waktu ke waktu. 

## B. Deskripsi dua algoritma pilihan
>>>>>>> e7d76eb1561c03acdfee7af14af78579a410392c

Untuk mengurutkan daftar game berdasarkan tahun rilis nya, studi kasus ini menerapkan dua algoritma iteratir dan rekursif yaitu: 
1. Selection sort(iteratif) mengunakan nested loop untuk membagi array menjadi yang terurut dan belum terurut. Algoritma bekerja dengan mencari game yang memiliki tahun rilis paling kecil dari semua data yang belum di urutkan, lalu menukar posisi tahu rilis tersebut ke posisi paling depan(teratas).

2. Quick sort(rekursif) bekerja dengan cara memecah data menjadi bagian yang lebih kecil memakai fungsi memangil quick sort itu sendri. Algoritma ini mengambil tahun rilis yang berada di urutan tengah yang di gunakan sebagai pivot, kemudian memindahkan tahun yang lebih kecil ke kiri dan yang lebih besar ke kanan. Setelah dibagi, kedua sisi di urutkan lagi dengan cara yang sama sampai semua nya diurutkan.


<<<<<<< HEAD
C. Cara Menjalankan

D. Screenshot tampilan Aplikasi

E. Metode Pengujian

F. Tabel Running Time
   
G. Grafik Perbandingan Running Time

H.  Analisis Perbandingan Kedua Algoritma
=======
## C. Metode Pengujian 

Sampel pengujian diambil dari dataset kaggle.com/datasets/gregorut/videogamesales dengan ukuran input n = 100 - 1000 yang dibagi menjadi 6 variasi ukuran input data misalny seperti 100, 300, 400, 600, 800 dan 1000
data valid. Sebelum di lakukan pengujian, baris yang memiliki nilai year kosong atau nilai yang tidak valid di buang terlebih dulu. Setiap ukuran sampel diambil langsung dari dataset asli dan diberikan dengan susunan yang sama persis kepada selcrtion sort dan quick sort agar hasil perbandingan performa kedua nya adil.

Pengujian akan dilakukan dengan tiga kondisi yaitu best case, average case dan worst case. Pada skenario best case, data disusun dengan keadaan terurut naik berdasrkan tahun nya(pivot tengah pada Quick Sort agar pembagian partisi seimbang sisi kanan dan kiri). Pada average case data disusun secara acak untuk menggambarkan kondisi normal. Pada skenario worst case, data terurut naik diuji dengan pemilihan pivot elemen awal atau akhir pada Quick Sort sehingga pembagian partisi menjadi berat sebelah dan proses pengurutan yang berjalan jauh lebih lama. Waktu eksekusi diukur khusus pada proses pengurutan saja dalam satuan milidetik (ms) menggunakan fungsi timer presisi tinggi beserta pencatatan jumlah perbandingannya, lalu hasilnya dirangkum dalam tabel dan grafik.

## D. Screenshot tampilan Aplikasi

## E. Cara Menjalankan


## F. Tabel Running Time
   
## G. Grafik Perbandingan Running Time

## H.  Analisis Perbandingan Kedua Algoritma
>>>>>>> e7d76eb1561c03acdfee7af14af78579a410392c

