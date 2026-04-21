#!/bin/bash
# Task 19: Git Repository Operations | Aim: Demonstrate essential Git commands for version control

echo "=== Task 19: Git Repository Operations ==="

# Initialize a new repository
git init vtu_lab_project
cd vtu_lab_project

# Configure user identity
git config user.name "VTU Student"
git config user.email "student@vtu.ac.in"

# Create initial files
echo "# VTU Lab Project" > README.md
echo "console.log('Hello VTU');" > app.js

# Stage and commit
git add .
git commit -m "Initial commit: Add README and app.js"

# Check status and log
git status
git log --oneline

# Modify a file and commit
echo "console.log('Version 2');" >> app.js
git add app.js
git commit -m "feat: Update app.js with version 2"

# View diff between commits
git diff HEAD~1 HEAD

# Create .gitignore
cat > .gitignore << 'EOF'
node_modules/
*.log
.env
target/
*.class
EOF

git add .gitignore
git commit -m "chore: Add .gitignore"

# View full log
git log --oneline --graph

# Tag a release
git tag -a v1.0.0 -m "Release version 1.0.0"
git tag

echo "=== Git operations complete ==="
