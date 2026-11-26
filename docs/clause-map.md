# XPointer clause map

Pin: XPointer Framework, XPointer element() Scheme, and XPointer xmlns() Scheme, W3C Recommendations, 25 March 2003. One ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xptr#`, prefix `xptr`.

The xpointer() scheme (World Wide Web Consortium, 2002, work in progress) is not a Recommendation and is not a class.

Extractor section ids are stolen by definition anchors in these HTML files (`dt-must`, `NT-ChildSequence`, and others). Clause numbers below are the recommendation's own numbers, prefixed because each recommendation restarts at 1. `ontology/extracted-manifest.txt` is the extractor output. This map is the leaf set.

## Reference decisions

| Cited edition | Modeled edition | Test | Edge |
| --- | --- | --- | --- |
| XML Information Set. World Wide Web Consortium, 2001. | XML Information Set (Second Edition), 4 February 2004 (`gufo-infoset` `79df01ee`) | T2 | `markup:alignsWith`. Not imported. Not subclassed. |
| Extensible Markup Language (XML) 1.0 (Second Edition). World Wide Web Consortium, 2000. | XML 1.0 (Fifth Edition, 26 November 2008) | T2 | `markup:alignsWith` for the document only. `xml1:Element` is not declared. |
| Namespaces in XML. World Wide Web Consortium, 1999. | Namespaces in XML 1.0 (Third Edition, 8 December 2009) | T2 | `markup:alignsWith` from `NamespaceBinding` to `xmlns:PrefixBinding`. Not imported. `xmlns:PrefixBinding` is not declared. |
| XML Schema Part 1. World Wide Web Consortium, 2001. | none | T4 | The schema-determined identifier names the base-type walk. Schema properties are not redeclared. |
| RFC 2396 (1995), RFC 3023 (2001), RFC 2119, RFC 2732, RFC 2279, Unicode Standard (no edition) | none | T4 | Citation. No URI class and no media-type class. |

A pointer addresses information items. It is not a subclass of an information item. The Second Edition adds in-scope namespace information items that the 2001 citation's tabulated properties do not use.

The reasoned spine imports gUFO and markup only.

## Framework

| Clause | Leaf | Phase | Status | Term |
| --- | --- | --- | --- | --- |
| fw-1 | yes | P2 | encoded | `XPointerLanguage`. The four RFC 3023 media types are named in the comment, not as a class. |
| fw-1.1 | yes | P2 | recorded | RFC 2119 words and the XML EBNF citation. Not a class. |
| fw-1.2 | yes | P2 | encoded | `Pointer`, `PointerPart`, `Scheme`, `XPointerProcessor`, `Application`, `PointerError`, `NamespaceBindingContext`, `Subresource`. |
| fw-2 | yes | P2 | encoded | `FrameworkConformance`, `XmlDocumentResource`, `ExternalParsedEntity`. The PSVI property inventory is not redeclared. |
| fw-3 | yes | P2 | encoded | `PointerEvaluation`, `XmlResource`. |
| fw-3.1 | yes | P2 | encoded | Syntax classes and `SyntaxError`. Circumflex escaping is a character procedure, named in the comment. |
| fw-3.2 | yes | P2 | encoded | `ShorthandPointer`, `ElementAddress`, the three identifier kinds, `IdentificationFailure`. Document order is not an OWL function. |
| fw-3.3 | yes | P2 | encoded | `SchemeBasedPointer`, `UnqualifiedSchemeName`. Left-to-right first success is not an OWL function. |
| fw-3.4 | yes | P2 | encoded | `NamespaceBinding`, `NamespaceBindingContext`. Carrying a binding to the right is not an OWL function. |
| fw-4 | yes | P2 | recorded | Unicode repertoire. The bibliographic entry has no edition. |
| fw-4.1 | yes | P2 | recorded | Four escaping contexts. UTF-8 percent-encoding is not an OWL function. No URI class. |
| fw-4.2 | yes | P2 | recorded | Examples. They use the xpointer() scheme, which is not encoded. |
| fw-A | no | P2 |  | Parent of the two reference leaves. |
| fw-A.1 | yes | P2 | recorded | Bibliographic individuals in `ontology/citations.ttl`. |
| fw-A.2 | yes | P2 | recorded | Non-normative citations, including the xpointer() scheme. |

## element() scheme

| Clause | Leaf | Phase | Status | Term |
| --- | --- | --- | --- | --- |
| el-1 | yes | P2 | encoded | `ElementScheme`, local part `element`. |
| el-2 | yes | P2 | encoded | `ElementSchemeConformance`. |
| el-3 | yes | P2 | encoded | `ElementSchemeData`, `ChildSequence`, `ElementPointerPart`. The nth-child walk is not an OWL function. Failure to identify an element is not a framework error. |
| el-A | yes | P2 | recorded | Citations already recorded. The appendix dates the Framework 2002; the pin is 25 March 2003. |

## xmlns() scheme

| Clause | Leaf | Phase | Status | Term |
| --- | --- | --- | --- | --- |
| ns-1 | yes | P2 | encoded | `XmlnsScheme`, local part `xmlns`. |
| ns-2 | yes | P2 | encoded | `XmlnsSchemeConformance`. |
| ns-3 | yes | P2 | encoded | `XmlnsPointerPart`, `XmlnsSchemeData`, `contributesBinding`. The part addresses nothing. Reserved-prefix filters are not a cardinality. The other part of the example is the xpointer() scheme and is not axiomatized. |
| ns-A | yes | P2 | recorded | Citations already recorded. |
| ns-B | yes | P2 | recorded | The xpointer() scheme only. Not encoded. |

## gUFO shapes

| Construct | Particular | Stereotype | Note |
| --- | --- | --- | --- |
| Language, pointer, scheme, binding, address, identifier | abstract individual | `AbstractIndividualType` | A namespace binding is not a relator. The prefix and the namespace name are abstract. |
| `XmlResource` | object | `Kind` of `FunctionalComplex` | |
| `XmlDocumentResource`, `ExternalParsedEntity` | object | `SubKind` | Disjoint. The document aligns with `xml1:Document`. The entity does not. |
| `XPointerProcessor`, `Application` | object | `Kind` of `Object` | The comment contains "no finer gUFO class". They are software components, not events. |
| `PointerEvaluation` | event | `EventType` | Gloss begins "An event in which". |
| `PointerError` and its two children | situation | `SituationType` | Subclass of `markup:Violation`. Absence of an address is not inferred to be a failure. |
| Conformance classes | abstract individual | `AbstractIndividualType` | Subclass of `markup:Constraint`. |

No quality is declared. No competency question has an expected count of 0.
