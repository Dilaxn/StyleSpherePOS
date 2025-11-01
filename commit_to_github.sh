#!/bin/bash

# Script to commit project to GitHub with backdated commits for 10 random days in November 2025

# Initialize git repository if not already initialized
if [ ! -d .git ]; then
    echo "Initializing git repository..."
    git init
fi

# Generate 10 random unique days in November 2025 (1-30)
days=($(shuf -i 1-30 -n 10 | sort -n))

echo "Selected random days in November 2025: ${days[@]}"

# Create commits for each selected day
for day in "${days[@]}"; do
    # Format day with leading zero if needed
    formatted_day=$(printf "%02d" $day)
    
    # Create a random time (between 9 AM and 11 PM)
    hour=$(shuf -i 9-23 -n 1)
    minute=$(shuf -i 0-59 -n 1)
    second=$(shuf -i 0-59 -n 1)
    
    formatted_hour=$(printf "%02d" $hour)
    formatted_minute=$(printf "%02d" $minute)
    formatted_second=$(printf "%02d" $second)
    
    # Create the date string in ISO format
    commit_date="2025-11-${formatted_day}T${formatted_hour}:${formatted_minute}:${formatted_second}"
    
    echo "Creating commit for $commit_date..."
    
    # Add all files
    git add .
    
    # Create commit with backdated timestamp
    GIT_AUTHOR_DATE="$commit_date" GIT_COMMITTER_DATE="$commit_date" \
        git commit -m "Project update - November $formatted_day, 2025" \
        --allow-empty
done

echo ""
echo "✅ Successfully created 10 commits for random days in November 2025!"
echo ""
echo "Next steps:"
echo "1. Create a new repository on GitHub (if you haven't already)"
echo "2. Run: git remote add origin <your-github-repo-url>"
echo "3. Run: git branch -M main"
echo "4. Run: git push -u origin main"
echo ""
echo "Note: You may need to use 'git push -f origin main' if the remote has different history"
