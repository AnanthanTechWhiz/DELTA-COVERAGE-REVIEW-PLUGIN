# Delta Code Coverage Review Plugin

A Jenkins plugin to calculate and review delta code coverage for pull requests.

## Features

- Parses JaCoCo XML coverage reports.
- Detects changed lines in pull requests.
- Calculates coverage for only the changed lines ("delta coverage").

## Prerequisites

- Java 11 or 17
- Maven 3.6+
- Jenkins 2.361.1 or higher

## Build Instructions

1. **Clone the repository:**
   ```sh
   git clone <your-repo-url>
   cd delta-coverage-review-plugin
   ```

2. **Build the plugin:**
   ```sh
   mvn clean package
   ```

   The resulting `.hpi` file will be in the `target/` directory.

## Install in Jenkins

1. Go to **Manage Jenkins > Manage Plugins > Advanced**.
2. Upload the generated `.hpi` file from `target/`.
3. Restart Jenkins if required.

## Usage

Add the following step to your Jenkins Pipeline:

```groovy
deltaCoverageReview()
```

This will:
- Parse the JaCoCo XML report (default: `jacoco.xml` in workspace).
- Detect changed lines in the current pull request.
- Calculate and print delta coverage to the build log.

## Customization

- To use a different coverage report path or customize behavior, extend the plugin or modify the step parameters in your pipeline.

## Development

- Source code is in `src/main/java/io/incipere/deltacoverage/`.
- Main entry point: `DeltaCoverageStep.java`.

##