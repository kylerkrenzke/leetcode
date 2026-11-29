# LeetCode

Java solutions to LeetCode problems, with tests written in Groovy using Spock.

## Setup

Run these commands from the repository root. The [mise configuration](mise.toml) selects Amazon Corretto 25. With mise installed, trust the configuration and install the JDK:

```sh
mise trust
mise install
mise exec -- java -version
```

The [Gradle Wrapper](gradle/wrapper/gradle-wrapper.properties) provides Gradle 9.9.2. If you manage Java yourself, set `JAVA_HOME` to a JDK 25 installation and run the wrapper directly (`gradlew.bat` on Windows).

## Build and test

```sh
mise exec -- ./gradlew build
mise exec -- ./gradlew test
mise exec -- ./gradlew test --tests com.kkrenzke.leetcode.Problem238Spec
```

`build` compiles the project, runs its checks, and produces a JAR. `test` runs the full test suite, and `--tests` selects a single spec. Open `build/reports/tests/test/index.html` after a test run to view the report.

## Project layout

- [Java solutions](src/main/java/com/kkrenzke/leetcode) live in `src/main/java`.
- [Spock specifications](src/test/groovy/com/kkrenzke/leetcode) live in `src/test/groovy` and use the same package as the solutions.
- [build.gradle](build.gradle) configures the Java and Groovy plugins, Groovy 6.0.0, Spock 2.5 for Groovy 6.0, and JUnit Platform via the JUnit 6.0.0 BOM. Dependencies come from Maven Central.

## Problems

| Problem | Solution | Tests |
| --- | --- | --- |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | [Problem238.java](src/main/java/com/kkrenzke/leetcode/Problem238.java) | [Problem238Spec.groovy](src/test/groovy/com/kkrenzke/leetcode/Problem238Spec.groovy) |
