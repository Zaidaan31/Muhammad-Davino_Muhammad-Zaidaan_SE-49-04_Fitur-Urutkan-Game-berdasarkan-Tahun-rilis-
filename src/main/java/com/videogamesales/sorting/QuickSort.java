
package com.videogamesales.sorting;

import com.videogamesales.model.Game;

public class QuickSort implements SortingStrategy {

    private final boolean firstElementPivot;
    private long comparisonCount;

    
    public QuickSort() {
        this(false);
    }

  
    public QuickSort(boolean firstElementPivot) {
        this.firstElementPivot = firstElementPivot;
    }

    @Override
    public void sort(Game[] games) {
        comparisonCount = 0;

        if (games.length > 1) {
            if (firstElementPivot) {                              
                quickSortFirstPivot(games, 0, games.length - 1);  
            }else{                                             
                quickSort(games, 0, games.length - 1);
            }                                                     
        }
    }
        private void quickSortFirstPivot(Game[] games, int low, int high) {
        while (low < high) {
            int pivot = games[low].getYear();
            int boundary = low;

            for (int j = low + 1; j <= high; j++) {
                comparisonCount++;

                if (games[j].getYear() < pivot) {
                    swap(games, ++boundary, j);
                }
            }

            swap(games, low, boundary);

            if (boundary - low < high - boundary) {
                quickSortFirstPivot(games, low, boundary - 1);
                low = boundary + 1;
            } else {
                quickSortFirstPivot(games, boundary + 1, high);
                high = boundary - 1;
            }
        }
    }

    private void swap(Game[] games, int a, int b) {
        Game temp = games[a];
        games[a] = games[b];
        games[b] = temp;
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
}
