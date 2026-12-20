# ToDoList_Basic
### A basic implementation of a To-Do List in Java as a CLI tool.

Made for this Roadmap.sh project:
https://roadmap.sh/projects/task-tracker

## Class diagram of main components:
```mermaid
classDiagram
    class Main
    Main: -JsonStorage storage
    Main: -SimpleLogger logger

    Main *-- JsonStorage
    Main *-- SimpleLogger

    class Command <<interface>>
    Command: +execute()
    Command <|.. AddCommand
    Command <|.. UpdateCommand
    Command <|.. DeleteCommand
    Command <|.. ListCommand
    Command <|.. MarkCommand

    class SimpleCommandFactory {
        +createCommand() Command
    }

    SimpleCommandFactory <.. JsonStorage
    SimpleCommandFactory <.. SimpleLogger
    SimpleCommandFactory <.. Main
    Command <.. SimpleCommandFactory

    Command <.. Main
```

## Current structure:
* Uses a `Task` class to represent a task
* `Command` interface is used to represent a single input command
* `Command`'s are produced by a `SimpleCommandFactory` class
* `JsonStorage` is used to write and read tasks from a JSON file (will create the file if it doesnt exist)
* `JsonStringParser` is used to parse a `Task` into JSON -ready string and vice versa

## AI Usage:
AI was used to perform code review and creation of Issues. Code was written entirely by me as well as (not so good) structure of the project
