# How the PDC Lab modules work together

## Team responsibilities
- Masroor owns the Swing application entry point.
- Hamza implements URL scoring and local execution modes.
- Abdullah implements the TCP coordinator and worker processes.
- The three modules share the Java package pdc.
- The build compiles the modules into one class directory.

## User input
- The GUI accepts one URL per line.
- The input area starts with two example URLs.
- Load file replaces the input with the selected file contents.
- The file chooser keeps file selection inside the GUI.
- File-reading exceptions appear in the status label.

## Scan preparation
- The scan method reads the text area when Compare is clicked.
- Each input line is trimmed.
- Blank lines are filtered out.
- An empty list produces the Enter URLs status.
- The spinner supplies the thread count for the two parallel local modes.

## Swing lifecycle
- The main method creates the window on the event dispatch thread.
- The Compare button is disabled before background work starts.
- SwingWorker performs the scans off the event dispatch thread.
- The done callback updates the table after scoring completes.
- The finally block re-enables Compare after success or failure.

## Shared scoring contract
- Detector.score accepts a single URL string.
- URI parsing supplies the scheme and host.
- The accepted schemes are HTTP and HTTPS in lowercase.
- A missing host or parsing error returns -1.
- All execution modes share this same scoring method.

## Scheme and host signals
- Plain HTTP adds one point.
- HTTPS adds zero points for the scheme check.
- A host made of digits and dots adds two points.
- The numeric-host check uses a regular expression.
- These checks operate directly on the URL string and parsed URI.

## Additional scoring signals
- User information in the URI adds two points.
- The keyword check lowercases the input with Locale.ROOT.
- The keywords are verify, login, password, and urgent.
- A keyword match adds two points once for the rule.
- A URL longer than 100 characters adds one point.

## Sequential baseline
- The sequential path streams the prepared list.
- The stream maps each URL through Detector.score.
- It collects the values in a primitive integer array.
- Input order determines the order of scores.
- The app uses this array as the comparison baseline.

## Fixed thread pool
- Detector.parallel creates an executor with the selected thread count.
- It builds one Callable per URL.
- invokeAll waits for the submitted jobs to complete.
- The returned futures are read in input order.
- The executor is shut down in a finally block.

## Fork/Join pool
- Detector.forkJoin allocates an output array before starting tasks.
- The root task spans the whole input list.
- A task scores its range directly when it contains 32 URLs or fewer.
- A larger task divides the range at its midpoint.
- The pool shuts down after the root task returns.

## Local agreement
- App runs the three local modes on the same prepared list.
- Arrays.equals checks sequential scores against the fixed-pool scores.
- A second equality check compares sequential and Fork/Join scores.
- A mismatch raises an exception before results are displayed.
- This comparison covers both score values and ordering.

## Local timing
- System.nanoTime supplies the timestamps.
- Each local mode has its own measured interval.
- The GUI converts nanoseconds to milliseconds.
- Speedup divides sequential time by fixed-pool time.
- Efficiency divides speedup by the selected thread count and reports a percentage.

## Distributed entry point
- The local comparison runs before the TCP scan.
- App sends the prepared input list to Master.scan.
- The GUI passes worker ports 5001 and 5002.
- Master refuses an empty port list.
- The coordinator returns a score array to the GUI.

## Partitioning
- Master creates one job per configured worker port.
- Range boundaries use each worker index and the total URL count.
- Each job receives a contiguous slice of the input.
- The partition boundaries cover the list in input order.
- A worker can receive an empty slice when there are more workers than URLs.

## Coordinator connections
- Master uses a fixed pool sized to the port list.
- Each job opens its own socket.
- The connection target is 127.0.0.1 at the assigned port.
- The connection timeout is three seconds.
- The socket read timeout is ten seconds.

## Request framing
- The coordinator wraps the socket output in DataOutputStream.
- Each request begins with an integer URL count.
- The URLs follow in their original slice order.
- Each URL is written with writeUTF.
- The coordinator flushes the request before it reads scores.

## Worker listener
- Worker takes its bind port from the first command-line argument.
- It binds a ServerSocket on the loopback address.
- The listener accepts connections in a loop.
- Each accepted socket has a ten-second read timeout.
- The worker closes the accepted socket after serving it.

## Worker scoring
- DataInputStream reads the request count first.
- The worker rejects negative counts and counts above 100000.
- It reads each URL with readUTF.
- Each input is scored using Hamza's Detector.score.
- The worker writes one integer score per URL and flushes the output.

## Response ordering
- The response scores follow the request order.
- Each coordinator job reads exactly its assigned number of integers.
- The coordinator writes scores into the corresponding output indices.
- Each job owns a separate contiguous output range.
- Master awaits all job futures before returning the shared array.

## Distributed agreement
- App compares the TCP score array against its sequential baseline.
- Matching results add distributed timing to the status label.
- A difference raises a distributed mismatch exception inside the TCP block.
- The surrounding catch presents TCP errors as a Workers unavailable status.
- The method can still return its local scores after a TCP error.

## Result display
- The GUI retrieves the finished score array in the done callback.
- The previous table rows are cleared.
- Each row pairs a URL with its matching score.
- A negative score is labeled Invalid.
- Scores of two or more are Suspicious and other valid scores are Low risk.

## CSV output
- Export CSV opens a save dialog.
- The file starts with URL,Score,Result as its header.
- The URL field is surrounded by double quotes.
- Embedded double quotes in URLs are doubled.
- The file uses the current rows from the result table.

## Build and launch
- build.ps1 finds Java sources in the three collaborator directories and tests.
- javac targets Java 17 and writes class files to out.
- The build launches pdc.Smoke and checks its exit code.
- Launch pdc.App with out on the classpath to open the GUI.
- Run a pdc.Worker process on each GUI-configured port to enable TCP scoring.

## Smoke test
- The smoke test scans a benign example, a numeric HTTP example, and an invalid string.
- The expected scores are 0, 5, and -1.
- The test compares the local parallel arrays with the sequential result.
- An argument enables the test's distributed comparison.
- The test throws an assertion error when a result differs.

## Reading the benchmark
- The GUI times one run per mode for each click.
- The fixed-pool and Fork/Join paths include pool setup work.
- The distributed interval includes connections and request-response traffic.
- Small batches can spend proportionally more time on setup.
- Scores and timings answer separate questions about correctness and execution cost.

## Integration boundaries
- Masroor's GUI controls the execution sequence and displays the combined results.
- Hamza's scoring code is called by both the GUI's local modes and the worker processes.
- Abdullah's coordinator links the GUI to the worker scoring path over TCP.
- The workers listen on the same machine through loopback.
- The smoke test verifies that all paths agree when the worker processes are available.
