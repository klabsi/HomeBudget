#!/bin/bash

echo "Stopping service container..."
docker stop service

echo "Removing service container..."
docker rm service

echo "Removing service image..."
docker rmi homebudget-service

echo "Running the run command..."
cd .. && ./gradlew clean

echo "Running the bootJar command..."
./gradlew bootJar

echo "Running docker-compose..."
docker-compose up -d

echo "Script completed."