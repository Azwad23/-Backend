#!/usr/bin/env bash
# Render build script

echo "Starting build process..."

# Install dependencies and build
./mvnw clean package -DskipTests

echo "Build completed successfully!"