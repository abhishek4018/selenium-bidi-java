#!/bin/bash

# Selenium BiDi Java Project - GitHub Setup Script
# This script helps you push the project to GitHub

echo "🚀 Selenium BiDi Java Project - GitHub Setup"
echo "============================================"
echo ""

# Check if we're in a git repository
if [ ! -d ".git" ]; then
    echo "❌ Error: Not in a git repository"
    echo "Please run this script from the selenium-bidi-java directory"
    exit 1
fi

# Check if remote already exists
if git remote get-url origin >/dev/null 2>&1; then
    echo "ℹ️  Remote 'origin' already exists:"
    git remote get-url origin
    echo ""
    read -p "Do you want to update it? (y/n): " -n 1 -r
    echo ""
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        git remote remove origin
    else
        echo "Keeping existing remote. Exiting."
        exit 0
    fi
fi

# Get GitHub username
echo "📝 Please provide your GitHub information:"
echo ""
read -p "Enter your GitHub username: " GITHUB_USERNAME

if [ -z "$GITHUB_USERNAME" ]; then
    echo "❌ Error: GitHub username is required"
    exit 1
fi

# Repository name
REPO_NAME="selenium-bidi-java"

echo ""
echo "🔗 Setting up remote repository..."
echo "Repository: https://github.com/$GITHUB_USERNAME/$REPO_NAME"
echo ""

# Add remote
git remote add origin "https://github.com/$GITHUB_USERNAME/$REPO_NAME.git"

# Set main branch
git branch -M main

echo "✅ Remote added successfully!"
echo ""
echo "📋 Next steps:"
echo "1. Go to https://github.com/new"
echo "2. Create a new repository named: $REPO_NAME"
echo "3. Make it PUBLIC (recommended for portfolio)"
echo "4. DO NOT initialize with README, .gitignore, or license"
echo "5. Click 'Create repository'"
echo ""
echo "6. After creating the repository, run:"
echo "   git push -u origin main"
echo ""
echo "🎯 Or run this script again after creating the repository to push automatically:"
echo "   ./setup_github.sh --push"
echo ""

# Check if --push flag is provided
if [ "$1" = "--push" ]; then
    echo "🚀 Pushing to GitHub..."
    echo ""
    if git push -u origin main; then
        echo ""
        echo "🎉 Success! Your Java project is now on GitHub:"
        echo "   https://github.com/$GITHUB_USERNAME/$REPO_NAME"
        echo ""
        echo "📊 Repository includes:"
        echo "   ✅ Complete Selenium BiDi Java project"
        echo "   ✅ Maven build system with TestNG"
        echo "   ✅ Page Object Model implementation"
        echo "   ✅ Cross-browser support (Chrome, Firefox, Edge)"
        echo "   ✅ Professional project structure"
        echo "   ✅ Comprehensive test suite"
        echo "   ✅ Log4j2 logging configuration"
        echo ""
        echo "🔧 Next steps:"
        echo "   - Add topics: selenium, java, automation, testing, maven, testng"
        echo "   - Set up GitHub Actions for CI/CD"
        echo "   - Create issues for future enhancements"
        echo "   - Add collaborators if needed"
    else
        echo "❌ Push failed. Please check:"
        echo "   - Repository exists on GitHub"
        echo "   - You have proper permissions"
        echo "   - Your authentication is working"
        echo ""
        echo "💡 Try:"
        echo "   - Using SSH: git remote set-url origin git@github.com:$GITHUB_USERNAME/$REPO_NAME.git"
        echo "   - Using Personal Access Token instead of password"
        echo "   - Checking your Git configuration"
    fi
fi
