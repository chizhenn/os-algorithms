# Operating Systems Algorithms

Simulations of core OS algorithms (CPU scheduling, file and memory allocation, deadlock avoidance, page replacement and synchronisation), written in Java, C++ and Python for Operating Systems lab work.

Operating Systems group project.

| Topic | Algorithm | File |
|---|---|---|
| CPU scheduling | FCFS (with CPU idle handling) | `FCFSScheduling.java` |
| CPU scheduling | SJF (non-preemptive) | `SJFScheduling.java` |
| File allocation | Sequential and indexed | `FileAllocation.java` |
| Memory allocation | Best-fit | `best_fit_allocation.py` |
| Memory allocation | First-fit | `FirstFitAllocation.java` |
| Deadlock avoidance | Banker's algorithm (safe sequence) | `bankers_algorithm.cpp` |
| Page replacement | FIFO (fault count and rate) | `FIFOPageReplacement.java` |
| Synchronisation | Dining philosophers (deadlock-free) | `dining_philosophers.py` |

## Run
```bash
javac FCFSScheduling.java && java FCFSScheduling
g++ bankers_algorithm.cpp -o bankers && ./bankers
python best_fit_allocation.py
```
All programs read their input interactively.
