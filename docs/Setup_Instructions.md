# Setup Instructions

## Prerequisites
- Java 17+ (JDK)
- Maven 3.9+

## Verify Java
Run:

```bash
java -version
javac -version
```

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/meditrack-1.0.0-SNAPSHOT.jar
```

## Optional: Manual TestRunner

```bash
java -ea -cp target/classes com.airtribe.meditrack.test.TestRunner
```

