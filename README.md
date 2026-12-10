# PDC Lab Project

This Java 17 project checks URL strings for common phishing indicators and compares four ways to run the same CPU-based scoring algorithm. It parses URLs locally and does not visit them. Scores are heuristic indicators.

## How the team built it

| Collaborator | Module | Contribution |
| --- | --- | --- |
| Masroor Dar (247158) | `Masroor/App.java` | Built the Swing interface for entering URLs, loading a text file, choosing a thread count, comparing execution times, and exporting the result table as CSV. |
| Hamza (247151) | `Hamza/Detector.java` | Implemented the shared scoring rules and three local execution modes using a sequential stream, a fixed thread pool, and a Fork/Join pool. |
| Abdullah Warraich (247338) | `Abdullah/Master.java` and `Abdullah/Worker.java` | Implemented the TCP coordinator and worker processes. The coordinator splits the URL list and puts the returned scores back in input order. |

The scoring method is shared by all four paths. This lets the interface compare both correctness and timing across implementations. The initial project import contains the integrated code. The three collaborator branches contain reconstructed module histories made from the finished snapshots.

## How a scan works

1. Paste one URL per line or load a text file. The GUI trims whitespace and skips blank lines.
2. Select a thread count and click **Compare**. A Swing background worker times the sequential, fixed-pool, and Fork/Join runs and checks that their scores match.
3. The detector accepts HTTP and HTTPS URLs with a host. It adds one point for HTTP, two for a numeric hostname, two for user information, two for a matching keyword such as `verify` or `login`, and one for a URL longer than 100 characters.
4. The coordinator attempts a distributed run on ports 5001 and 5002. It sends each worker the size and contents of one batch, reads the integer scores, and checks the combined results against sequential scoring. When workers are unavailable, the GUI still displays local results.
5. The table shows the URL, score, and label. A score of `-1` is **Invalid**, a score of two or more is **Suspicious**, and a score of zero or one is **Low risk**. Click **Export CSV** to save the table.

The GUI reports single-run timings. Parallel speedup is sequential time divided by fixed-pool time. Parallel efficiency is that speedup divided by the selected thread count, expressed as a percentage. TCP workers bind to `127.0.0.1` and run as separate processes on the same computer.

## Build and run

From the repository root in PowerShell with JDK 17 or newer:

```powershell
.\build.ps1
```

The build compiles the Java sources and runs the local smoke test. To exercise the TCP path, start one worker in each of two terminals:

```powershell
java -cp out pdc.Worker 5001
java -cp out pdc.Worker 5002
```

Run the GUI or the distributed smoke test from another terminal:

```powershell
java -cp out pdc.App
java -cp out pdc.Smoke distributed
```
