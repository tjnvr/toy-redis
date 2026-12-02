package com.github.tjnvr;

import com.github.tjnvr.config.DefaultLineParser;
import com.github.tjnvr.config.DefaultConfigLoader;
import lombok.extern.log4j.Log4j2;
import lombok.val;

import java.io.File;

@Log4j2
public class App {

    static void main(String[] args) {
        val unused = DefaultConfigLoader.builder()
                .lineParser(new DefaultLineParser())
                .absoluteConfigurationPath(args.length > 0 ? new File(args[0]).getAbsolutePath() : null)
                .build()
                .load();
        log.info("configuration loaded");
    }
}
