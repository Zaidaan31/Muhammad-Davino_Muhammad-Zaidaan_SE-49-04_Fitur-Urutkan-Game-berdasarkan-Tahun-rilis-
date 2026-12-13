
package com.videogamesales.service;

import com.videogamesales.model.Game;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public List<Game> readGames(String filePath) throws IOException {
        List<Game> games = new ArrayList<>();

        try (Reader reader = Files.newBufferedReader(
            Path.of(filePath), StandardCharsets.UTF_8);
            CSVParser parser = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .setIgnoreEmptyLines(true)
            .build()
            .parse(reader)) {

            for (CSVRecord record : parser) {
                String name = record.get("Name");
                String yearValue = record.get("Year");
                String genre = record.get("Genre");
                String publisher = record.get("Publisher");

                if (yearValue == null || yearValue.isBlank()) {
                    continue;
                }

                try {
                    int year = (int) Double.parseDouble(yearValue);

                    if (year <= 0) {
                        continue;
                    }

                    games.add(new Game(
                            name,
                            year,
                            genre,
                            publisher == null ? "" : publisher
                    ));

                } catch (NumberFormatException e) {
                    continue;
                }
            }
        }

        return games;
    }
}
