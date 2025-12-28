package com.seekr;

public class DriveSearchTask implements Runnable {

    private final String drivePath;
    private final String fileName;
    private final SearchCommand command;

    public DriveSearchTask(String drivePath, String fileName) {
        this.drivePath = drivePath;
        this.fileName = fileName;
        // Request the "where" command flyweight from the factory
        this.command = CommandFactory.getCommand("where");
    }

    @Override
    public void run() {
        command.execute(drivePath, fileName);
    }
}
