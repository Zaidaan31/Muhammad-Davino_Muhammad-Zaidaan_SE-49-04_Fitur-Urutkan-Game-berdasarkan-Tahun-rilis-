package com.videogamesales.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import com.videogamesales.model.BenchmarkResult;
import com.videogamesales.model.Game;
import com.videogamesales.sorting.QuickSort;
import com.videogamesales.sorting.SelectionSort;
import com.videogamesales.sorting.SortingStrategy;

public class BenchmarkService {

    private static final int MIN_WARMUP_RUNS = 5;
    private static final long MIN_WARMUP_NANOS = 500_000_000L;
    private static final int MEASURED_RUNS = 11;

    public BenchmarkResult runBenchmark(
            List<Game> games,
            String algorithm,
            int inputSize,
            String scenario) {

        if (inputSize < 2 || inputSize > games.size()) {
            throw new IllegalArgumentException(
                    "Ukuran input harus antara 2 dan " + games.size()
            );
        }

        List<Game> testData = new ArrayList<>(
                games.subList(0, inputSize)
        );

        prepareScenario(testData, scenario);

        Game[] input = testData.toArray(new Game[0]);

        SortingStrategy sortingStrategy = createStrategy(algorithm);

        warmUp(sortingStrategy, input);

        double executionTime = measureMedianTime(sortingStrategy, input);

        return new BenchmarkResult(
                algorithm,
                scenario,
                inputSize,
                sortingStrategy.getComparisonCount(),
                executionTime
        );
    }

    private SortingStrategy createStrategy(String algorithm) {
        if (algorithm.equals("Selection Sort")) {
            return new SelectionSort();
        }

        if (algorithm.equals("Quick Sort")) {
            return new QuickSort();
        }

        throw new IllegalArgumentException("Algoritma tidak dikenal.");
    }

    private void warmUp(SortingStrategy sortingStrategy, Game[] input) {
        long startTime = System.nanoTime();
        int runs = 0;

        while (runs < MIN_WARMUP_RUNS
                || System.nanoTime() - startTime < MIN_WARMUP_NANOS) {
            sortingStrategy.sort(input.clone());
            runs++;
        }
    }

    private double measureMedianTime(
            SortingStrategy sortingStrategy,
            Game[] input) {

        long[] durations = new long[MEASURED_RUNS];

        for (int i = 0; i < MEASURED_RUNS; i++) {
            Game[] data = input.clone();

            long startTime = System.nanoTime();
            sortingStrategy.sort(data);
            durations[i] = System.nanoTime() - startTime;
        }

        Arrays.sort(durations);

        return durations[MEASURED_RUNS / 2] / 1_000_000.0;
    }

    private void prepareScenario(
            List<Game> games,
            String scenario) {

        switch (scenario) {
            case "Best Case (Terurut Naik)":
                games.sort(
                        Comparator.comparingInt(Game::getYear)
                );
                break;

            case "Average Case (Acak)":
                Collections.shuffle(games, new Random(42));
                break;

            case "Worst Case (Terurut Naik, Pivot Awal)":
                games.sort(
                        Comparator.comparingInt(Game::getYear)
                                .reversed()
                );
                break;

            default:
                throw new IllegalArgumentException(
                        "Skenario tidak dikenal."
                );
        }
    }
}
