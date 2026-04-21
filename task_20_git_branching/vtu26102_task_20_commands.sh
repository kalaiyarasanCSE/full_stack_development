#!/bin/bash
# Task 20: Git Branching & Merge Conflict | Aim: Demonstrate branching, merging, and conflict resolution

echo "=== Task 20: Git Branching & Merge Conflict ==="

# Initialize repo
git init branch_demo && cd branch_demo
git config user.name "VTU Student"
git config user.email "student@vtu.ac.in"

# Initial commit on main
echo "Line 1: Main content" > file.txt
git add . && git commit -m "Initial commit on main"

# Create and switch to feature branch
git checkout -b feature/login
echo "Line 2: Login feature added" >> file.txt
git add . && git commit -m "feat: Add login feature"

# Switch back to main and make conflicting change
git checkout main
echo "Line 2: Main branch update" >> file.txt
git add . && git commit -m "fix: Update main branch"

# Attempt merge (will cause conflict)
echo "--- Attempting merge (expect conflict) ---"
git merge feature/login || true

# Show conflict markers
echo "--- Conflict in file.txt ---"
cat file.txt

# Resolve conflict manually
cat > file.txt << 'EOF'
Line 1: Main content
Line 2: Main branch update
Line 2: Login feature added (merged)
EOF

git add file.txt
git commit -m "merge: Resolve conflict between main and feature/login"

# View branch graph
git log --oneline --graph --all

# Delete merged branch
git branch -d feature/login

echo "=== Branching demo complete ==="
