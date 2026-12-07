<<<<<<< HEAD
# PDC LAB PROJECT — Java 17
Distributed Phishing URL Detector
CPU-only educational heuristic scanner. No URLs are fetched. Scores are not proof of phishing.

## Setup
Masroor creates an empty GitHub repository named `PDC-LAB-PROJECT`, extracts this ZIP, opens PowerShell in its root, runs `git init -b main`, `git add .`, `git commit -m "Initial PDC Lab Project"`, `git remote add origin https://github.com/masroordar005-hue/PDC-LAB-PROJECT.git`, `git push -u origin main`. Invite Hamza and Abdullah in Settings > Collaborators. Each accepts and clones the repository on their own laptop. Each configures their own Git name and GitHub-associated email. Each runs `git checkout -b masroor` (or hamza or abdullah), then `git push -u origin masroor` (substitute own branch). Do not initialize over the existing project; use a fresh repository or coordinate a migration.

## Build and run
`Set-ExecutionPolicy -Scope Process Bypass -Force`
` .\build.ps1 ` compiles and runs smoke tests. In two separate terminals in the root run `java -cp out pdc.Worker 5001` and `java -cp out pdc.Worker 5002`. In a third run `java -cp out pdc.App`. Optional distributed test: `java -cp out pdc.Smoke distributed`.
Workers bind to loopback for safety; cross-machine worker networking and MPI are not implemented. The three laptops are development clients, not distributed worker hosts.

## Development
Masroor edits Masroor/ (GUI, benchmarking, CSV). Hamza edits Hamza/ (heuristics, executor, ForkJoin). Abdullah edits Abdullah/ (socket protocol, partitioning). Shared tests and build changes should be coordinated and committed manually. Each runs their own Laptop-NAME/run.ps1 from their clone. The watcher checks every ten minutes, builds and tests, commits only actual module changes and pushes. Review edits before saving; do not edit during build/commit. Stop with Ctrl+C. No artificial changes, backdating, or guaranteed count. Use pull requests to merge into main, resolve integration conflicts and rerun tests. Do not use squash if preserving genuine commit history is required.

## Limitations
No MPI, performance charts, repeated benchmark trials, or authenticated remote workers yet. GUI timings are single-run measurements. Windows PowerShell and GUI were not execution-tested; Java compilation and local/distributed smoke tests passed on Linux with Java 17 target.
=======
# PDC-LAB-PROJECT
>>>>>>> 6b8a78fb8f6b5b5a9afc8f3cf7911a6fed5e9acb
