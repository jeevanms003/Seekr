package com.seekr;

import java.io.File;

public class SeekrCLI {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java -cp bin com.seekr.SeekrCLI <filename>");
            System.out.println("Example: java -cp bin com.seekr.SeekrCLI my_file.txt");
            return;
        }

        String fileName = args[0];

        File[] roots = File.listRoots();

        for (File root : roots) {
            new Thread(
                    new DriveSearchTask(root.getPath(), fileName)).start();
        }
    }
}
