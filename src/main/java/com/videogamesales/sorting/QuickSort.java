
package com.videogamesales.sorting;

import com.videogamesales.model.Game;

public class QuickSort implements SortingStrategy {

    private long comparisonCount;

    @Override
    public void sort(Game[] games) {
        comparisonCount = 0;

        if (games.length > 1) {
            quickSort(games, 0, games.length - 1);
        }
    }

    private void quickSort(Game[] games, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(games, low, high);

            quickSort(games, low, pivotIndex);
            quickSort(games, pivotIndex + 1, high);
        }
    }

    private int partition(Game[] games, int low, int high) {
        int middle = low + (high - low) / 2;
        int pivot = games[middle].getYear();

        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
                comparisonCount++;
            } while (games[i].getYear() < pivot);

            do {
                j--;
                comparisonCount++;
            } while (games[j].getYear() > pivot);

            if (i >= j) {
                return j;
            }

            Game temp = games[i];
            games[i] = games[j];
            games[j] = temp;
        }
    }

    @Override
    public long getComparisonCount() {
        return comparisonCount;
    }
}
