# Conway's Game of Life

A desktop implementation of Conway's Game Of Life using Java & Java Swing

## Features
- Draw cells by clicking and dragging, erase with right button
- Start and pause simulation
- Generation counter
- Save and load boards as text files
- wrap-around edges

## How 2 run

 
From the folder containing the `.java` files:
 
```bash
javac *.java
java GameOfLife
```

## Controls
 
| Action | Control |
| --- | --- |
| Draw cells | Left click or drag |
| Erase cells | Right click or drag |
| Run or stop the simulation | Start / Pause |
| Reset the board and counter | Clear |
| Save the board | Save |
| Open a saved board | Load |


## Rules
 
1. A live cell with 2 or 3 live neighbors survives.
2. A dead cell with exactly 3 live neighbors becomes alive.
3. All other cells die or stay dead.

## Project structure
 
| File | Responsibility |
| --- | --- |
| `Board.java` | Game rules, state, saving and loading |
| `BoardPanel.java` | Board rendering and mouse input |
| `GameOfLife.java` | Main window and controls |

 
## Roadmap
TBA
 
