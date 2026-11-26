package com.hiltonroscoe.gufo.xpointer;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The pointer module, its examples, and the alignment.
 * Infoset, XML, and Namespaces are not imported: the cited editions differ.
 * Coverage is global so each encoded leaf resolves in these files.
 */
class PointerGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xptr#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void pointerPassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/pointer.ttl"),
                ROOT.resolve("ontology/pointer-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/infoset#",
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/citation#",
                    "https://hiltonroscoe.com/ns/gufo/xdm#",
                    "https://hiltonroscoe.com/ns/gufo/grove#",
                    "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
                    "https://hiltonroscoe.com/ns/gufo/serialization#")) {
                assertFalse(text.contains("owl:imports <" + iri + ">"), file + " " + iri);
            }
            for (String banned : List.of(
                    "xml1:Element a owl:Class",
                    "<https://hiltonroscoe.com/ns/gufo/xml#Element> a owl:Class",
                    "rdfs:subClassOf xml1:Element",
                    "rdfs:subClassOf <https://hiltonroscoe.com/ns/gufo/xml#Element>",
                    "infoset:InformationItem a owl:Class",
                    "infoset:ElementInformationItem a owl:Class",
                    "infoset:NamespaceInformationItem a owl:Class",
                    "<https://hiltonroscoe.com/ns/gufo/infoset#InformationItem> a owl:Class",
                    "<https://hiltonroscoe.com/ns/gufo/infoset#ElementInformationItem> a owl:Class",
                    "xmlns:PrefixBinding a owl:Class",
                    "<https://hiltonroscoe.com/ns/gufo/xmlns#PrefixBinding> a owl:Class",
                    "rdfs:subClassOf xmlns:PrefixBinding",
                    "rdfs:subClassOf <https://hiltonroscoe.com/ns/gufo/xmlns#PrefixBinding>",
                    "xptr:XpointerScheme a owl:Class")) {
                assertFalse(text.contains(banned), file + " " + banned);
            }
        }

        var cqs = CqCatalog.read(ROOT.resolve("cq/pointer-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = Siblings.file(ROOT, "gufo-markup", "ontology/foundational.ttl");
        assertTrue(Files.isRegularFile(markup), "sibling ontology is required and was not found: " + markup);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }
}
