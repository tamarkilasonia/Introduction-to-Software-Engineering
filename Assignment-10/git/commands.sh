# Assignment 10, Problem 3: Git
# Answer sheet: one command (or command pair) per step.
# The URL https://github.com/myproject comes from the task, it is not a real repository.

# 1. Download the entire repository, including the latest version
git clone https://github.com/myproject
cd myproject

# 2. Start tracking the new file f1
git add f1

# 3. Include the new version of the modified file f2 in the next snapshot
git add f2

# 4. Remove f3 from the next snapshot (earlier snapshots keep it)
git rm f3

# 5. Create the snapshot with the log message
git commit -m "f1 new, f2 changed, f3 deleted"

# 6. Create the branch testing
git branch testing

# 7. Switch to the branch testing
git checkout testing          # or: git switch testing

# 8. f2 was changed again in an editor: new snapshot on testing
git commit -a -m "f2 changed again"
# (same as: git add f2  followed by  git commit -m "f2 changed again")

# 9. Merge testing with hotfix (run while testing is checked out)
git merge hotfix
# Other direction: git checkout hotfix  followed by  git merge testing

# 10. Upload the master branch to the server
git push origin master
