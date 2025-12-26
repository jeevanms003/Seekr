package com.seekr;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class WhereCommandFlyweight implements SearchCommand {

    @Override
    public void execute(String drivePath, String fileName) {
        System.out.println("[SCAN] Scanning Drive: " + drivePath + " ...");
        try {
            String command = "cmd /c where /r " + drivePath + " " + fileName;

            ProcessBuilder pb = new ProcessBuilder(command.split(" "));
            pb.redirectErrorStream(true);

            Process process = pb.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                System.out.println("[FOUND] [" + drivePath + "] " + line);
                found = true;
            }

            if (!found) {
                System.out.println("[x] No results in: " + drivePath);
            }

        } catch (Exception e) {
            System.out.println("[!] Error searching: " + drivePath);
        }
    }
}
