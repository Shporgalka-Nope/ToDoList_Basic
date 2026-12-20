# ToDoList_Basic
### A basic implementation of a To-Do List in Java as a CLI tool.

Made for this Roadmap.sh project:
https://roadmap.sh/projects/task-tracker

### Usage
Download latest build from releases and use this command in your command prompt.<br>
Launch from directory where ```todo.jar``` file is located.

General structure<br>
```java -jar todo.jar [command] [args]```
Available commands:<br>
|Command|Args|Meaning|example|
|---|---|---|---|
|add|description|Adds a new task with given description|```add "New task"```|
|update|id, new description|Updates task with given id and sets new description|```update 1 "New description"```|
|delete|id|Deletes task with given id|```delete 1```|
|list|type (optional)|Prints all or only tasks with given status (look below)|```list```, ```list todo```|
|mark-in-progress|id|Changes status of task with given id to "in progress"|```mark-in-progress 1```|
|mark-done|id|Changes status of task with given id to "done"|```mark-done 1```|
### Task statuses
done, todo, in-progress

### Class diagram of main components:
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

### Current structure:
* Uses a `Task` class to represent a task
* `Command` interface is used to represent a single input command
* `Command`'s are produced by a `SimpleCommandFactory` class
* `JsonStorage` is used to write and read tasks from a JSON file (will create the file if it doesnt exist)
* `JsonStringParser` is used to parse a `Task` into JSON -ready string and vice versa

### AI Usage:
AI was used to perform code review and creation of Issues. Code was written entirely by me as well as (not so good) structure of the project
