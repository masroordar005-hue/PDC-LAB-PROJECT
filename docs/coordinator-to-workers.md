# Trace URL batches through the TCP workers and back to the GUI

The GUI calls Master.scan with ports 5001 and 5002. Master partitions the inputs into contiguous ranges and sends each range to a loopback worker. Worker calls Detector.score for each URL and sends back integer scores. Master restores input order and the GUI compares the array to the sequential result.
