# Tron Legacy - v1 (In Progress)

This project is a refactored and enhanced version of a classic Tron game. This document details the initial refactoring efforts and the current state of the project.

## Refactoring and Maintenance (In Progress)

The primary goal of the refactoring is to improve the maintainability and extensibility of the codebase by applying modern software design principles and patterns.

### 1. Package Restructuring and MVC Implementation

The original flat package structure has been reorganized into a multi-package structure following the Model-View-Controller (MVC) design pattern.

*   **`com.tron.model`**: Contains the data and business logic of the game.
*   **`com.tron.view`**: Contains the UI components of the game.
*   **`com.tron.controller`**: Contains the controller logic that connects the model and the view.

### 2. Separation of Concerns

The original `Game.java` and `TronMap.java` classes have been refactored to separate their responsibilities.

*   **`Game.java` -> `GameController.java` and `MainView.java`**: The UI creation has been moved to `MainView`, while the application logic is in `GameController`.
*   **`TronMap.java` -> `TronMap.java` (abstract model), `MapView.java`**: The rendering logic has been moved to `MapView`.

## Current State

The project is currently in a state where the basic MVC structure is in place. The main menu and game mode selection are functional. The game can be started, but there are no win/loss conditions implemented yet. The high score system is not yet implemented.

## How to Run the Game

To run the game, compile and run the `com.tron.Main` class.

```bash
javac -d build -sourcepath src/main/java src/main/java/com/tron/Main.java
java -cp build com.tron.Main
```