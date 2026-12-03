package com.hiltonroscoe.gufo.xpointer;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille text is the Event-B source. The harness translator builds the
 * Rodin save the checker reads, and a formula that checker rejects stays
 * recorded in the registry.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Path EVENTB = ROOT.resolve("eventb");
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String PREFIX = "xptr:EventB-";
    private static final Pattern ROW = Pattern.compile(
            "(" + Pattern.quote(PREFIX) + "[A-Za-z0-9_-]+) a ebcov:EventBCoverage ;(.*?)"
                    + "(?=\\n\\S+ a ebcov:EventBCoverage ;|\\Z)",
            Pattern.DOTALL);
    private static final Pattern COMPONENT = Pattern.compile("ebcov:rodinComponent \"([^\"]+)\"");
    private static final List<String> REJECTED_ASSIGNMENTS = List.of(
            "binding \u2254 binding\u222a{prefix\u21a6namespaceName}",
            "child \u2254 child+1",
            "index \u2254 index+1",
            "data \u2254 ^caret",
            "errors \u2254 errors+1");
    private static final String REJECTED_PREDICATE =
            "address \u2208 {e | identifier(e)=token}";
    private static final List<String> SAVE_EXTENSIONS = List.of(
            ".buc", ".bum", ".bpr", ".bps", ".bpo", ".bcm", ".bcc");

    @Test
    void reasonedModulesDoNotImportTheEventBVocabulary() throws Exception {
        try (Stream<Path> files = Stream.of(ROOT.resolve("ontology"), ROOT.resolve("cq"))
                .flatMap(EventBBehaviorTest::turtle)) {
            for (Path file : files.toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertFalse(text.contains(VOCABULARY), file.toString());
            }
        }
    }

    @Test
    void developmentsMatchTheRegistryAndTheCheckerRejectsTheRecordedFormulas() throws Exception {
        assertTrue(Files.isDirectory(EVENTB));
        String registry = Files.readString(EVENTB.resolve("xpointer-eventb-coverage.ttl"), StandardCharsets.UTF_8);
        assertFalse(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xptr#>"));
        assertFalse(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xptr#pointer>"));
        try (Stream<Path> paths = Files.walk(EVENTB)) {
            for (Path path : paths.toList()) {
                if (!Files.isRegularFile(path)) {
                    continue;
                }
                String name = path.getFileName().toString();
                for (String extension : SAVE_EXTENSIONS) {
                    assertFalse(name.endsWith(extension), path.toString());
                }
            }
        }
        try (Stream<Path> developments = Files.list(EVENTB)) {
            List<Path> directories = developments.filter(Files::isDirectory).toList();
            assertFalse(directories.isEmpty());
            for (Path development : directories) {
                Path generated = CamilleProject.generate(development);
                Set<String> ids = EventBText.check(generated, rowsFor(registry, generated), PREFIX);
                assertFalse(ids.isEmpty(), development.toString());
            }
        }
        for (String assignment : REJECTED_ASSIGNMENTS) {
            assertTrue(registry.contains(assignment), assignment);
            assertThrows(IllegalArgumentException.class, () -> EventBText.parseAssignment(assignment));
        }
        assertTrue(registry.contains(REJECTED_PREDICATE));
        assertThrows(IllegalArgumentException.class, () -> EventBText.parsePredicate(REJECTED_PREDICATE));
    }

    private static String rowsFor(String registry, Path generated) throws Exception {
        Set<String> stems = new java.util.HashSet<>();
        try (Stream<Path> paths = Files.list(generated)) {
            for (Path path : paths.toList()) {
                String name = path.getFileName().toString();
                int dot = name.lastIndexOf('.');
                stems.add(dot < 0 ? name : name.substring(0, dot));
            }
        }
        Matcher rows = ROW.matcher(registry);
        StringBuilder kept = new StringBuilder();
        while (rows.find()) {
            String body = rows.group(2);
            Matcher component = COMPONENT.matcher(body);
            if (!component.find()) {
                kept.append(rows.group()).append('\n');
                continue;
            }
            String file = component.group(1);
            int dot = file.lastIndexOf('.');
            String stem = dot < 0 ? file : file.substring(0, dot);
            if (stems.contains(stem)) {
                kept.append(rows.group()).append('\n');
            }
        }
        return kept.toString();
    }

    private static Stream<Path> turtle(Path directory) {
        try {
            return Files.list(directory).filter(path -> path.getFileName().toString().endsWith(".ttl"));
        } catch (Exception failure) {
            throw new IllegalStateException(directory.toString(), failure);
        }
    }
}
