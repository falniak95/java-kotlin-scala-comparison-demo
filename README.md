# Java vs Kotlin vs Scala: Same Task, Three Languages

This project implements the same small task in **Java**, **Kotlin**, and **Scala**: define a simple order type, create a list of orders, filter by status, sum the amounts, and print the result. You can compare syntax, null safety, and style side by side.


This project written for medium article: [How to Choose Between Java, Kotlin, and Scala](https://medium.com/@falniak95/50af5d3cf3bb).


## What You Need

- **JDK 17 or 21** (for all three)
- **Kotlin** 1.9+ (optional if using IDE; for CLI: [kotlinlang.org/docs/command-line](https://kotlinlang.org/docs/command-line.html))
- **Scala** 3 (optional if using IDE; for CLI: [scala-lang.org](https://www.scala-lang.org/download/))

## Quick Run (Java only)

```bash
cd java
javac -d out src/*.java
java -cp out Main
```

## Java

```bash
cd java
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Kotlin (with Kotlin compiler)

```bash
cd kotlin
kotlinc src/Main.kt -include-runtime -d app.jar
java -jar app.jar
```

Or open the `kotlin` folder in IntelliJ IDEA and run `Main.kt`.

## Scala (with Scala 3)

```bash
cd scala
scalac -d out src/*.scala
scala -cp out Main
```

Or use sbt/IDE: `sbt run` in the `scala` folder if you add a build.sbt.

## What to Compare

- **Verbosity:** How many lines for the same logic?
- **Null safety:** How does each language handle optional or missing values?
- **Collections:** Filter/map/sum style in each language.
- **Readability:** Which version do you find clearer for your team?

See the Medium article for a full comparison of Java, Kotlin, and Scala for general development and specific niches.
