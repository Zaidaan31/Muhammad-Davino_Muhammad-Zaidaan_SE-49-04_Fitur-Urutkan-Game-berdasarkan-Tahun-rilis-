
package com.videogamesales;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.videogamesales.model.Game;
import com.videogamesales.service.GameService;
import com.videogamesales.sorting.QuickSort;
import com.videogamesales.sorting.SelectionSort;
import com.videogamesales.sorting.SortingStrategy;

public class Main {

    public static void main(String[] args) {
        GameService gameService = new GameService();
        Scanner scanner = new Scanner(System.in);

        try {
            List<Game> games = gameService.loadGames("data/vgsales.csv");

            boolean running = true;

            while (running) {
                System.out.println("\n========================================");
                System.out.println("       VIDEO GAME SALES ANALYZER");
                System.out.println("========================================");
                System.out.println("Total data tersedia: " + games.size());
                System.out.println();
                System.out.println("PILIH ALGORITMA SORTING");
                System.out.println("1. Selection Sort");
                System.out.println("2. Quick Sort");
                System.out.println("3. Keluar");
                System.out.println("========================================");
                System.out.print("Pilihan Anda: ");

                String choice = scanner.nextLine();

                SortingStrategy sortingStrategy = null;
                String algorithmName = "";

                switch (choice) {
                    case "1":
                        sortingStrategy = new SelectionSort();
                        algorithmName = "SELECTION SORT";
                        break;

                    case "2":
                        sortingStrategy = new QuickSort();
                        algorithmName = "QUICK SORT";
                        break;

                    case "3":
                        running = false;
                        System.out.println("\nTerima kasih telah menggunakan aplikasi!");
                        continue;

                    default:
                        System.out.println("\nPilihan tidak valid. Silakan coba lagi.");
                        continue;
                }

                Game[] sortedGames = games.toArray(new Game[0]);

                System.out.println("\nMemproses data menggunakan " + algorithmName + "...");

                long startTime = System.nanoTime();

                sortingStrategy.sort(sortedGames);

                long endTime = System.nanoTime();

                double executionTime = (endTime - startTime) / 1_000_000.0;

                System.out.println("\n========================================");
                System.out.println("           " + algorithmName);
                System.out.println("========================================");
                System.out.println("Data berhasil diurutkan!");
                System.out.println("Jumlah data          : " + sortedGames.length);
                System.out.println("Jumlah perbandingan  : " + sortingStrategy.getComparisonCount());
                System.out.printf("Waktu eksekusi       : %.3f ms%n", executionTime);

                System.out.println("\n10 DATA PERTAMA");
                gameService.displayGames(Arrays.asList(sortedGames), 10);

                System.out.println("\nTekan Enter untuk kembali ke menu...");
                scanner.nextLine();
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca dataset: " + e.getMessage());
        }

        scanner.close();
    }
}
