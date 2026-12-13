
package com.videogamesales.service;

import com.videogamesales.model.Game;

import java.io.IOException;
import java.util.List;

public class GameService {

    private CSVReader csvReader;

    public GameService() {
        this.csvReader = new CSVReader();
    }

    public List<Game> loadGames(String filePath) throws IOException {
        return csvReader.readGames(filePath);
    }

    public void displayGames(List<Game> games, int limit) {
        System.out.println("NAME                                | YEAR   | GENRE           | PUBLISHER");
        System.out.println("----------------------------------------------------------------------------");

        int count = Math.min(limit, games.size());

        for (int i = 0; i < count; i++) {
            System.out.println(games.get(i));
        }

        System.out.println("----------------------------------------------------------------------------");
        System.out.println("Total data ditampilkan: " + count);
        System.out.println("Total data tersedia: " + games.size());
    }
}
