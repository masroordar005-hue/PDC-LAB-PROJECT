# Explain how smoke tests verify the linked modules

Run build.ps1 to compile the GUI, detector, coordinator, workers, and smoke test together. Smoke checks the expected scores and agreement among the local modes. With both TCP workers running, java -cp out pdc.Smoke distributed checks that the TCP results match the local results in input order.
