package com.videogamesales.sorting;
import com.videogamesales.model.Game;
public interface SortingStrategy {
    void sort(Game[] games);

    long getComparisonCount();
}
