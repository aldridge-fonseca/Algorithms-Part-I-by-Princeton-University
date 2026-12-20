# Algorithms Part I — Princeton University coursework

Archived Java coursework implementations for union-find/percolation, deques, collinear points, and the 8-puzzle.

> Status: archived coursework; preserved for reference, not actively maintained.

## Overview

This repository contains coursework code committed in 2018–2019 while working through Princeton University's Algorithms, Part I materials. It is a learning archive rather than a reusable library or production application. The code depends on Princeton's `algs4` course library and is preserved as originally written.

Course background: [Algorithms, Part I](https://www.coursera.org/learn/algorithms-part1) and the [Princeton Algorithms course library](https://algs4.cs.princeton.edu/).

The original README reports assignment scores of 100% for Assignments 1–3 and 99% for Assignment 4. Those scores are preserved here as a historical author report; the repository does not include grader transcripts to verify them.

## Contents

| Directory | What it contains |
| --- | --- |
| [Assignment 1 Percolation](Assignment%201%20Percolation/) | Percolation model using weighted quick union-find plus a Monte Carlo statistics client. |
| [Assignment 2 Deques and Randomized Queues](Assignment%202%20Deques%20and%20Randomized%20Queues/) | Generic deque, randomized queue, and permutation client implementations. |
| [Assignment 3 Collinear Points](Assignment%203%20Collinear%20Points/) | Point and line-segment types with brute-force and faster collinear-segment searches. |
| [Assignment 4 8Puzzle](Assignment%204%208Puzzle/) | Board representation and A*-style solver scaffolding for the 8-puzzle assignment. |

`Main.java` is an empty placeholder and `.idea/` contains historical IDE metadata.

## Quick start

Java 17 or a compatible JDK is required. Download Princeton's course library once, then compile each assignment into `build/`:

```bash
mkdir -p lib build/percolation build/deques build/collinear build/puzzle
curl -fsSL https://algs4.cs.princeton.edu/code/algs4.jar -o lib/algs4.jar

javac -cp lib/algs4.jar -d build/percolation "Assignment 1 Percolation/"*.java
javac -cp lib/algs4.jar -d build/deques "Assignment 2 Deques and Randomized Queues/"*.java
javac -cp lib/algs4.jar -d build/collinear "Assignment 3 Collinear Points/"*.java
javac -cp lib/algs4.jar -d build/puzzle "Assignment 4 8Puzzle/"*.java
```

Run the percolation statistics client:

```bash
java -cp build/percolation:lib/algs4.jar PercolationStats 5 3
```

It prints the mean, standard deviation, and 95% confidence interval for the randomized trials; exact values vary because the experiment is random.

Run the permutation client with sample input:

```bash
printf 'alpha beta gamma\n' | java -cp build/deques:lib/algs4.jar Permutation 2
```

It prints two of the input words in random order.

## Known issues

The code here is kept exactly as it was submitted. These bugs were found during a 2026 review and deliberately **not** fixed in the archived code:

- `Board.neighbors()` in Assignment 4 computes moves from the loop's direction index instead of the blank tile's position, so it can produce the wrong neighbor boards.
- The `Solver` priority queue scores each candidate board with the current board's Manhattan distance instead of its own, so A* may not explore boards in true priority order.
- Calling `Solver.solution()` more than once returns an empty or partial sequence because the first call consumes the saved path.

Tested fixes are preserved, unmerged, on the [`fix/puzzle-neighbors-and-solution`](https://github.com/aldridge-fonseca/Algorithms-Part-I-by-Princeton-University/tree/fix/puzzle-neighbors-and-solution) branch ([pull request #2](https://github.com/aldridge-fonseca/Algorithms-Part-I-by-Princeton-University/pull/2)), if you ever need working versions.

## Limitations

- There is no project build system or automated test suite; commands above compile the assignment files directly.
- The Princeton `algs4` library is required but not vendored into this repository.
- Graphical clients using `StdDraw` require a display and were not part of the verification above.
- No input data files for the collinear-points or 8-puzzle clients are included.
- The implementations are preserved as coursework and are not hardened or packaged for reuse.
- The assignment scores reported in the original README cannot be independently verified from repository evidence.

## Contributing

This repository is preserved for reference and is not actively maintained. Issues or pull requests may not be reviewed.
