package com.seekr;

public class CommandFactory {

    private static final SearchCommand WHERE_COMMAND =
            new WhereCommandFlyweight();

    private CommandFactory() {}

    public static SearchCommand getWhereCommand() {
        return WHERE_COMMAND;
    }
}
