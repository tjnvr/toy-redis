package com.github.tjnvr.config;

import lombok.val;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DefaultConfigLoader {

    private static final String DEFAULT_CONFIG_PATH = "src/main/resources/default.redis.conf";
    private final String absConfigPath;
    private final LineParser lineParser;

    public DefaultConfigLoader(String absConfigPath, LineParser lineParser) {
        this.absConfigPath = absConfigPath;
        this.lineParser = lineParser;
    }

    public Config load() {
        try {
            val configBuilder = Config.builder();
            Files.readAllLines(absConfigPath != null ? Path.of(absConfigPath) : Path.of(DEFAULT_CONFIG_PATH))
                    .forEach(line -> populate(line, configBuilder));
            return configBuilder.build();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void populate(String line, Config.ConfigBuilder configBuilder) {
        val configEntry = lineParser.parse(line);
        if (configEntry == null) {
            return;
        }
        if (configEntry.keyWord().equals("port")) {
            if (configEntry.arguments().size() != 1) {
                throw new IllegalArgumentException("Expected one single argument for port got %d: %s".formatted(configEntry.arguments().size(), String.join("", configEntry.arguments())));
            }

            configBuilder.Port(Integer.parseInt(configEntry.arguments().getFirst()));
        }
    }

    public static ConfigLoader of(String absConfigPath) {
        return DefaultConfigLoader(
                new DefaultLineParser())
    }
}
