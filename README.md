# MazeSolver

## Overview
This project solves a maze by converting it into a weighted directed graph and then finding the shortest path from entrance (`I`) to exit (`U`).

Cell types in `maze.txt` have different traversal costs:
- `-` regular cell (cost 1)
- `=` slippery cell (cost 2)
- `I` entrance
- `U` exit
- `X` wall/inaccessible

## Why It Is Interesting
- Shows a practical graph modeling technique: mapping a 2D maze grid into graph vertices and edges.
- Uses weighted edges to represent terrain difficulty instead of just reachability.
- Connects file parsing, graph construction, and shortest-path algorithms in one workflow.

## Files
- `MazeSolver.java`: Maze parsing and graph generation/solving flow.
- `maze.txt`: Maze input.
- `mazeSolver.txt` and `tempMazeSolver.txt`: Generated/intermediate data files.

## Run
From this folder:

```bash
javac utils/*.java MazeSolver.java
java MazeSolver
```

## License
This project is licensed under the [GNU General Public License v3.0 (GPLv3)](LICENSE).
