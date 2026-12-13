
package com.videogamesales;

import com.videogamesales.model.Game;
import com.videogamesales.service.GameService;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        GameService gameService = new GameService();

        try {
            List<Game> games = gameService.loadGames("data/vgsales.csv");

            System.out.println("=================================");
            System.out.println("   VIDEO GAME SALES ANALYZER");
            System.out.println("=================================");
            System.out.println("Dataset berhasil dibaca!");

            gameService.displayGames(games, 10);

        } catch (IOException e) {
            System.out.println("Gagal membaca dataset: " + e.getMessage());
        }
    }
}
