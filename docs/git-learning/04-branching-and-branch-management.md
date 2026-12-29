Let's continue with Lesson 04 – Branching and Branch Management.

We have already discussed how to create a develop branch. 
Now let's understand how to publish branches to GitHub and how feature branches 
fit into our development workflow.
1. Push the develop branch to GitHub
   First, check your current branch:
   git branch

If develop has already been created, switch to it:
git switch develop

Now publish it:
git push -u origin develop

The -u option establishes an upstream relationship.

You can verify this with:
git branch -vv

You should see something similar to:
* develop  abc1234 [origin/develop] ...
  main     def5678 [origin/main] ...

The actual hashes and messages will differ.
2. Understand local and remote branches
   This is an important distinction.
   Name - Meaning
   main - Local main branch
   develop - Local development branch
   origin/main - Remote-tracking reference for GitHub's main
   origin/develop -	Remote-tracking reference for GitHub's develop
   Remember that origin is simply the conventional name given to the remote repository.

It is not a special GitHub command.

You can inspect your remote configuration using:
git remote -v

3. Create our first feature branch
   Now suppose we want to implement family registration.

We should not develop it directly in develop.

Instead:
git switch develop
git switch -c feature/family-registration

Check:
git branch

Expected structure:
develop
* feature/family-registration
  main

We have now created a separate development environment for family registration.
Why create feature branches from develop?
Because develop is our integration branch.

It contains the latest integrated development work. Creating a feature branch from it means 
the new feature starts with the latest shared development code.

4. What happens when we commit on a feature branch?
   Consider this example:
   Before feature development
   main
   Commit A

develop
Commit A

After creating a feature branch and making two commits
main
Commit A

develop
Commit A

feature/family-registration
Commit A → B → C

The feature branch advances, while main and develop remain at Commit A.

The new commits B and C are not automatically included in develop or main.

We will integrate them using a merge in our next lesson.
5. Should we push feature branches to GitHub?
   Yes. For ParishConnect, I recommend pushing feature branches too.

For example:
git push -u origin feature/family-registration


This allows us to:
- Create a Pull Request on GitHub.
- Review our own changes.
- Compare feature changes against develop.
- Keep a backup of the feature branch remotely.
  Even as a solo developer, this is valuable practice.
  
## practical exercise
Before creating the feature branch, make sure the develop branch exists and has been pushed.
create a develop branch inside main branch:
    git checkout -b develop main  OR  git switch -c develop main
    
Then execute:
git switch develop
git add .     - Stages changes from the working directory
git status
git push -u origin develop

## create a feature branch
git switch -c feature/family-registration
git branch

Afterwards, execute:
git branch -a


You should see local branches and their corresponding remote-tracking references.