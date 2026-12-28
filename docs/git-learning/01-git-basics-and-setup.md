## v0.1.0 – Project initialization
- Git is installed.
## Initialize Git 
Now we reach our first practical Git lesson.
Open PowerShell in the parish-connect directory.
Get-Location

Initialize the repository:
git init

You have now created a Git repository.  Understand what happened
Git created a hidden .git directory inside your project.

This directory contains Git's internal information, including:
- Commit history.
- Branch information.
- Tags.
- Repository configuration.
- References to tracked objects.
Your project files are not automatically committed just because you ran git init.

Add files to the staging area : git add .

Check repository status : git status
It tells you:
- Which files are untracked.
- Which files have been modified.
- Which files are staged.
- Whether your working directory is clean.

Set the main branch name : git branch -M main
We will use main as our stable branch.

Make the first commit
git commit -m "chore: initialize ParishConnect project"

## Create the first annotated tag : 
git tag -a v0.1.0 -m "ParishConnect project initialization"

## Connect to GitHub
Connect to GitHub
Create a new repository on GitHub.

Use:
- Repository name: parish-connect
- Visibility: Public (recommended for your portfolio, once you have checked that no personal data or secrets are included).
- Do not initialize it with a README, .gitignore or licence because we have already created our local repository.

GitHub will provide a repository URL. Use your actual URL in these commands:
git remote add origin https://github.com/YOUR_USERNAME/parish-connect.git
git remote -v
git push -u origin main
git push origin --tags


