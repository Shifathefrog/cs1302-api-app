# CSCI 1302 — API App Starter Code

This repository contains the starter application and examples for API App.
The course book owns the assignment requirements, deadlines, grading, and
submission instructions.

> The Fall 2026 book pages are being prepared and are not published yet.
> The links below are the planned publication destinations.

- [API App assignment](https://cs1302book.com/projects/cs1302-api-app/cs1302-api-app-index.html)
- [Working with RESTful JSON APIs](https://cs1302book.com/projects/cs1302-api-app/cs1302-api-app-api.html)
- [Git Feature Branch Workflow](https://cs1302book.com/projects/cs1302-api-app/cs1302-api-app-git.html)

## Requirements

- JDK 25 (Maven must also run on JDK 25).
- Apache Maven 3.9 or later.
- A graphical display for the JavaFX application; on Odin, use the course's
  X forwarding setup.

Maven supplies JavaFX 25.0.5 and Gson 2.15.0. Check your environment with
`java -version` and `mvn -version`.


## Run the Starter Application

From your private project checkout:

```sh
./run.sh
```

To run an included example:

```sh
./run.sh cs1302.api.example.PropertiesExample
./run.sh cs1302.api.example.OpenLibrarySearchApiExample
```

The script first runs `mvn -q clean compile verify`, then launches the selected
class. The Open Library example makes a network request. The properties example
reports whether API-key settings are present without printing their values.
Use `./run.sh --help` for usage.

To build without launching a GUI, run `mvn clean verify`. To generate Javadoc,
run `mvn javadoc:javadoc`; reports are generated under `target`.

## Layout

- `src/main/java/cs1302/api/`: the starter application and driver.
- `src/main/java/cs1302/api/example/`: API and configuration examples.
- `resources/`: local assets and `config.properties`.
- `meta/DEADLINE.md`: the submission reflection template.
- `meta/ATTRIBUTION.md`: the asset attribution template.

The bundled `resources/readme-banner.png` depicts an image from page 400
of *The Palm of Alpha Tau Api* (1880), as credited in the original README.

Keep the project repository private as required by the assignment. Follow the
book's instructions for tagging, pushing, and submitting on Odin.

`prepare-merge.sh FEATURE-BRANCH` preserves the course's feature-branch workflow.
It requires a clean working tree, switches to `main`, and commits a preparation
timestamp in this README. It does not merge the feature branch.

## Copyright and License

Copyright © Michael E. Cotterell, Bradley J. Barnes, and the University
of Georgia. The project description and skeleton code are licensed under
[CC BY-NC-ND 4.0](https://creativecommons.org/licenses/by-nc-nd/4.0/).
The content and opinions expressed here do not necessarily reflect the views
of nor are they endorsed by the University of Georgia or the University
System of Georgia.

## Feature Preparation Timestamps
