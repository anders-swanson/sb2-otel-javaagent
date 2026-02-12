# Still using Spring Boot 2.x? You can instrument your app with OpenTelemetry (OTEL)

Prerequisites:
- An OTEL collector endpoint
- Java
- Maven

### Download the OTEL Java Agent

Download the OTEL Java agent from the GitHub release, and place it in the root of this repo:

[otel javaagent](https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases)

### Build the JAR

```bash
mvn package
```

### Run with OTEL Java agent

Replace the `otel.exporter.otlp.endpoint` with your OTLP endpoint.

```bash
java -javaagent:./opentelemetry-javaagent.jar \
     -Dotel.service.name=greetings-app \
     -Dotel.exporter.otlp.endpoint=http://localhost:4318 \
     -jar ./target/otel-example-0.0.1-SNAPSHOT.jar
```

OTEL data (like logs) are now exported to your configured backend!

Logs:
![SigNoz logs](img.png)
