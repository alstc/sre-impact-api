#!/bin/bash

echo "Building SRE Impact API..."
mvn clean package -DskipTests

if [ $? -eq 0 ]; then
    echo "Build successful!"
    echo "To run the application:"
    echo "  mvn spring-boot:run"
    echo ""
    echo "Or using JAR:"
    echo "  java -jar target/sre-impact-api-1.0.0.jar"
else
    echo "Build failed!"
    exit 1
fi
