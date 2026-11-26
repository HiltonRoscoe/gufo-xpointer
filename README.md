# gUFO-XPointer

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xptr#`. Turtle prefix `xptr`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary.

The pin is three W3C Recommendations of 25 March 2003, one ontology:

- XPointer Framework, `references/REC-xptr-framework-20030325.html`
- XPointer element() Scheme, `references/REC-xptr-element-20030325.html`
- XPointer xmlns() Scheme, `references/REC-xptr-xmlns-20030325.html`

The xpointer() scheme is a 2002 work in progress. It is not a Recommendation and it is not encoded. The errata list for these recommendations had no correction in force; it is a citation, not an erratum that amends.

A pointer addresses information items. The recommendations cite XML Information Set (2001). The modeled information-set ontology is the Second Edition of 4 February 2004 (`gufo-infoset` `79df01ee3c2f90f9bda295dac64bb0a4145d7ff6`), so that ontology is not imported. The same test keeps XML 1.0 at the Second Edition of 2000 against the modeled Fifth Edition, and Namespaces in XML at the 1999 entry against the Third Edition of 8 December 2009. Alignment is `markup:alignsWith`. The namespace binding aligns with the namespace information item and with `xmlns:PrefixBinding`. This ontology does not redeclare an information-item class, does not declare `xml1:Element`, and does not declare `xmlns:PrefixBinding`.

The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file under `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is a test dependency.

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the gUFO use-rules audit, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the spine question list. `cq/pointer-cq.ttl` is the language. `cq/citations-cq.ttl` records the edition gaps. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import. `../gufo-citation` supplies the citation vocabulary for the citation record only.

Definitions in the Turtle are original wording. `xptr:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

```
references/                    Framework, element(), and xmlns(), 25 March 2003
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl Phase 1 examples. Empty
ontology/pointer.ttl           The language: pointers, schemes, resources, evaluation
ontology/pointer-abox.ttl      One document, one shorthand, one element() part, one xmlns() part
ontology/alignment.ttl         alignsWith for the information item, the element item, the namespace item, the prefix binding, and the XML document
ontology/citations.ttl         Edition record. Not imported by the spine
ontology/clauses.ttl           Leaf manifest
ontology/coverage.ttl          One Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

Scaffolded from gufo-spec-archetype `3f6325ee09f5019aab52a29f24d89942ff9286a9` with prefix `xptr` and namespace `https://hiltonroscoe.com/ns/gufo/xptr#`. `gufo-harness` is `5dcc208cdd1a5a9a20d4139408342d7806c3acdc`.
