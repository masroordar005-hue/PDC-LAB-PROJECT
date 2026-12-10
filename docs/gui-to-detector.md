# Explain how the GUI calls the three local scoring modes

App.java trims URL lines, drops blanks, and reads the thread count. A SwingWorker passes the same inputs to the sequential, fixed-pool, and Fork/Join methods in Detector.java. The GUI compares the score arrays and displays the results and timings.
