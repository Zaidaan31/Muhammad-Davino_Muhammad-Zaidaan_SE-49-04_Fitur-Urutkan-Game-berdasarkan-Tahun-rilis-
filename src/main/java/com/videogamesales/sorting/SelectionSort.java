
package com.videogamesales.sorting;

import com.videogamesales.model.Game;

public class SelectionSort implements SortingStrategy {

    private long comparisonCount;

    @Override
    public void sort(Game[] games) {
        comparisonCount = 0;

        for (int i = 0; i < games.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < games.length; j++) {
                comparisonCount++;

                if (games[j].getYear() < games[minIndex].getYear()) {
                    minIndex = j;
                }
            }

            Game temp = games[i];
            games[i] = games[minIndex];
            games[minIndex] = temp;
        }
    }

    @Override
    public long getComparisonCount() {
        return comparisonCount;
    }
}
