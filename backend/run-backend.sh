#!/bin/bash

docker compose down
docker compose up -d
sleep 15
mvn clean package -DskipTests
java -jar ./target/backend-0.0.1-SNAPSHOT.jar
docker compose down
