# Task 20: Git Branching & Merge Conflict
**Aim:** Demonstrate Git branching strategies and merge conflict resolution.

## Branching Strategy Used
```
main ──●──────────●──────●  (merge commit)
        \                /
feature  ●──────●───────
```

## Commands Covered
| Command | Description |
|---------|-------------|
| `git checkout -b <branch>` | Create and switch to new branch |
| `git merge <branch>` | Merge branch into current |
| `git branch -d <branch>` | Delete merged branch |
| `git log --graph --all` | Visualize branch history |

## Conflict Resolution Steps
1. Run `git merge` — conflict markers appear in file
2. Edit file to resolve `<<<<<<`, `=======`, `>>>>>>>`
3. `git add <file>` to mark resolved
4. `git commit` to complete merge

## Best Practices
- Use feature branches for every new feature
- Keep branches short-lived
- Always pull latest main before branching
