#!/bin/bash

# ===== CONFIGURATION =====
# Ye tumhare microservices ke folder names hain
services=("api-gateway" "auth-service" "discovery-server" "product-service" "user-service")

echo "🚀 Starting branch creation process..."

# ===== LOOP OVER SERVICES =====
for service in "${services[@]}"; do
    echo ""
    echo "======================================="
    echo "📌 Creating branch for: $service"
    echo "======================================="

    # Go to main branch and ensure it's updated
    git checkout main
    git pull origin main

    # Create a new branch
    git checkout -b "$service"

    # Remove all other service folders except current one
    for other in "${services[@]}"; do
        if [ "$other" != "$service" ]; then
            rm -rf "$other"
        fi
    done

    # Keep common-lib if needed, else remove (comment/uncomment as per need)
    # rm -rf common-lib

    # Stage the changes
    git add .

    # Commit the changes
    git commit -m "Keep only $service code in $service branch"

    # Push to remote
    git push origin "$service"

    echo "✅ Branch '$service' created and pushed!"
done

echo ""
echo "🎯 All branches created successfully!"
