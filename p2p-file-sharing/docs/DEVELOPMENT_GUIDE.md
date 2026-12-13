# Development guide

## Branch and pull request workflow

Use the shared branches `main` and `develop`, with feature branches:

```text
main
develop
feature/tracker
feature/peer-networking
feature/downloader
feature/security
feature/integration-testing
```

Start a feature from the latest `develop`:

```bash
git switch develop
git pull --ff-only origin develop
git switch -c feature/tracker
```

Commit focused, descriptive changes:

```bash
git add src/main/java/edu/itc/p2p/tracker src/test/java/edu/itc/p2p/tracker
git commit -m "Implement tracker peer registration"
```

Push and open a pull request targeting `develop`:

```bash
git push -u origin feature/tracker
gh pr create --base develop --title "Implement tracker peer registration" --body "Summary and test plan"
```

If GitHub CLI is not configured, push the branch and open the repository's Pull
Requests page in a browser. Do not merge directly to `main`; integrate completed
work through reviewed pull requests into `develop`, then release `develop` to
`main` when the team agrees.

## Review and integration

Before requesting review, run `./scripts/build.sh`, describe behavior and test
coverage in the PR, link related work, and call out shared-contract changes.
Reviewers should check correctness, clear failure behavior, tests, ownership
boundaries, and documentation. At least one teammate who understands the changed
module should approve. Resolve review threads before merging.

Integrate modules incrementally through `develop`. Coordinate PR order when one
module depends on another's API. Do not force-push shared branches or merge
unreviewed cross-module changes.

## Merge conflicts

Update the feature branch from `develop`, resolve only the conflicted files, then
run the targeted tests and full foundation build:

```bash
git fetch origin
git merge origin/develop
# Edit conflict markers and confirm the intended combined behavior.
./scripts/build.sh
git add <resolved-files>
git commit
git push
```

Ask the owner before resolving conflicts in their implementation. Never discard
another member's changes merely to make a merge clean.

## Ownership and shared contracts

Do not modify another member's owned files without their agreement. Before
changing shared DTOs, interfaces, or protocol formats, discuss the proposal with
all affected members and record agreement in the PR. Update contract documentation
and dependent modules together or in a coordinated sequence. Keep Java code
under `src/main/java`, unit tests under `src/test/java`, and do not treat disabled
test skeletons as completed tests.

## Local development

Use JDK 21 and Maven. Run `./scripts/build.sh` before pushing. The launcher
currently reports pending feature modules; it is not a running tracker or peer
client. `scripts/stop.sh` is likewise a placeholder until a managed server exists.
