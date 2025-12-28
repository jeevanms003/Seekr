package com.seekr;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {

    // Cache to store flyweight objects
    private static final Map<String, SearchCommand> commandCache = new HashMap<>();

    private CommandFactory() {
    }

    /**
     * Returns a flyweight instance of the requested command type.
     * If it exists in the cache, it is returned.
     * Otherwise, a new instance is created, cached, and returned.
     *
     * @param type The type of command (e.g., "where")
     * @return SearchCommand instance
     */
    public static SearchCommand getCommand(String type) {
        SearchCommand command = commandCache.get(type);

        if (command == null) {
            switch (type) {
                case "where":
                    command = new WhereCommandFlyweight();
                    System.out.println("[Factory] Creating new Flyweight for type: " + type);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown command type: " + type);
            }
            commandCache.put(type, command);
        } else {
            // Optional: for demonstration that it's returning a cached object
            // System.out.println("[Factory] Returning cached Flyweight for type: " + type);
        }

        return command;
    }
}
