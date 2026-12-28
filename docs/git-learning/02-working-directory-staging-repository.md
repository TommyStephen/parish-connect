## Git Lesson 2 – Working Directory, Staging Area and Repository
Git has three important areas.
1.  Understand the three areas
        Working Directory
        Your actual project files
        Where you create and edit files.

2.  Staging Area (Index)
        Changes selected for the next commit
        You decide which changes should be included.

3.  Local Repository
        Committed project history
        Git records a snapshot of the staged project.

Think of this as a three-stage process:
1. Working Directory: You make changes to your files.
2. Staging Area: You select which changes you want to commit.
3. Repository: You permanently record the staged snapshot in Git history.
   One important point: a commit is not simply a copy of one file. Git records a snapshot of the tracked project state.

Practical exercise using ParishConnect
   Open PowerShell in your project folder.

First check the status:
git status


You should see something similar to:
On branch main
nothing to commit, working tree clean


This means your working directory and staging area have no pending changes.
## Exercise A – Modify README.md
Open README.md and add the following section at the bottom:
## Development Approach

ParishConnect is developed incrementally.

Each development milestone is:
- Implemented and tested.
- Committed to Git.
- Documented in README.md and CHANGELOG.md.
- Tagged when the milestone is complete.

Save the file.

Now execute:
git status

You should see:
Changes not staged for commit:
modified: README.md

What does this mean?

You have modified the file, but Git has not yet been instructed to include the modification in the next commit.
## Exercise B – Inspect your changes
Execute:
git diff

This displays the difference between the working directory and the staging area.

You should see your newly added README lines.

Git uses these symbols:
- + indicates an added line.
- - indicates a removed line.
## Exercise C – Stage the change
    Execute:
    git add README.md

Now check:
git status

You should see:
Changes to be committed:
modified: README.md

Notice the difference: previously the file was under Changes not staged for commit. 
Now it is under Changes to be committed.

The change is in the staging area.
## Exercise D – Inspect staged changes
Execute:
git diff

You may notice that it displays nothing.

Why?

Because git diff compares the working directory with the staging area. 
They currently contain the same content.

Now execute:
git diff --cached

This displays the changes staged for the next commit, compared with the current commit.

This is a very important distinction:
Command	What it compares
git diff	Working Directory vs Staging Area
git diff --cached	Staging Area vs Last Commit

## Exercise E – Commit
Once satisfied with the staged changes:
git commit -m "docs: document development approach"

Then:
git status

You should again see:
nothing to commit, working tree clean

Congratulations! You have completed a full Git change cycle.
## What if you stage a file by mistake?
   This is an important practical situation.

Suppose you execute:
git add README.md

But then decide you don't want to include that file in the next commit.

You can remove it from the staging area without deleting your changes:
git restore --staged README.md

The file remains modified in your working directory.

This is different from:
git restore README.md

The second command discards unstaged changes and restores the file from the staging area. Be careful: this can cause you to lose work.

We'll explore recovery commands in detail in a later lesson.