package com.seekr;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class WhereCommandFlyweight implements SearchCommand {

    @Override
    public void execute(String drivePath, String fileName) {
        System.out.println("[SCAN] Scanning Drive: " + drivePath + " ...");
        try {
            // construct command properly to handle spaces in paths
            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "where", "/r", drivePath, fileName);
            pb.redirectErrorStream(true);

            Process process = pb.start();

            // buffer reader in try-block for auto close
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                boolean found = false;

                while ((line = reader.readLine()) != null) {
                    // Filter out the standard 'where' command info message if not found
                    if (line.trim().startsWith("INFO:")) {
                        continue;
                    }

                    System.out.println("[FOUND] [" + drivePath + "] " + line);
                    found = true;
                }

                if (!found) {
                    System.out.println("[x] No results in: " + drivePath);
                }
            }

        } catch (IOException e) {
            System.out.println("[!] Error searching: " + drivePath + " - " + e.getMessage());
        }
    }
}
