# CLI-Wedding-Venue-Bookings

Loads wedding records and prepares November venue availability and overbooking reports.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Loads wedding records and prepares November venue availability and overbooking reports.

## Stack and structure

Java SE; Java SE. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: ['1.8'].

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" final2016.WeddingUI
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `final2016.WeddingUI`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- {'file': 'weddings.txt (and src/final2016/weddings.txt duplicate)', 'format': '50 lines of bride#groom#YYYY-MM-DD#venue#integerGuestCount; venue Garden or Lake; dates November 2016', 'synthetic_strategy': 'Replace both copies with identical 50 fictional-person rows; preserve date range and both venues, include guest counts above/below capacities 130 and 160. No header; parser expects exactly 50 lines.'}

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. Entrypoint `final2016.WeddingUI` exited successfully in a headless local process; output correctness was not generally asserted. 

## Known limitations

- Constructors self-assign instead of inputs, so data fields remain unset; fixed 50 records and 30 days; availability condition inverted.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
