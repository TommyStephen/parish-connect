## This lesson will cover:
- What exactly is a Git commit?
- How commit hashes work.
- Understanding HEAD.  (Points to the current commit on checked out branch)
- Parent commits.
- git log and its different options.
- git show.
- How Git maintains project history.

## PS C:\data\parish-connect> git status
On branch main
Your branch is up to date with 'origin/main'.

Untracked files:
(use "git add <file>..." to include in what will be committed)
docs/git-learning/03-commits-and-history.md

nothing added to commit but untracked files present (use "git add" to track)
## PS C:\data\parish-connect> git log --oneline --decorate
26279d8 (HEAD -> main, origin/main) Git learning update
4ecf94a docs: document development approach
55f39ee (tag: v0.1.0) chore: initialize ParishConnect project
## PS C:\data\parish-connect> git log --oneline --graph --all
* 26279d8 (HEAD -> main, origin/main) Git learning update
* 4ecf94a docs: document development approach
* 55f39ee (tag: v0.1.0) chore: initialize ParishConnect project

## Now let's complete Lesson 03
First, stage your new teaching document:
git add docs/git-learning/03-commits-and-history.md
git status
git commit -m "docs: add Git commits and history lesson"
git push origin main
git log --oneline --decorate --graph --all

