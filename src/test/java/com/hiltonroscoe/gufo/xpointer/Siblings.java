package com.hiltonroscoe.gufo.xpointer;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Sibling checkouts sit beside this repository in CI.
 * {@code GUFO_SIBLINGS} is an optional directory that holds the same checkouts
 * when the process cannot write the parent of the repository.
 */
final class Siblings {

    private Siblings() {}

    static Path file(Path root, String repo, String relative) {
        Path beside = root.resolve("..").resolve(repo).resolve(relative).normalize();
        if (Files.isRegularFile(beside)) {
            return beside;
        }
        String override = System.getenv("GUFO_SIBLINGS");
        if (override != null && !override.isBlank()) {
            Path fromEnv = Path.of(override).resolve(repo).resolve(relative);
            if (Files.isRegularFile(fromEnv)) {
                return fromEnv;
            }
        }
        return beside;
    }
}
