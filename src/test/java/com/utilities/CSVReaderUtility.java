
package com.utilities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.ui.pojo.User;

public class CSVReaderUtility {

    public static Iterator<User> readCSVFile(String fileName) {

        Path csvPath = Paths.get(
                System.getProperty("user.dir"),
                fileName.replaceFirst("^[/\\\\]+", "")
        );

        List<User> userList = new ArrayList<>();

        try (CSVReader csvReader = new CSVReader(
                Files.newBufferedReader(csvPath))) {

            // Skip header
            csvReader.readNext();

            String[] line;

            while ((line = csvReader.readNext()) != null) {

                if (line.length < 3) {
                    throw new IllegalArgumentException(
                            "Invalid CSV row. Expected 3 columns in: "
                                    + csvPath
                    );
                }

                User user = new User(
                        line[0],
                        line[1],
                        line[2]
                );

                userList.add(user);
            }

        } catch (IOException | CsvValidationException e) {

            throw new RuntimeException(
                    "Unable to read CSV file: " + csvPath,
                    e
            );
        }

        if (userList.isEmpty()) {
            throw new IllegalStateException(
                    "No user test data found in: " + csvPath
            );
        }

        return userList.iterator();
    }
}
