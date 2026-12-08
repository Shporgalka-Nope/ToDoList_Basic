# ToDoList_Basic
### A basic implementation of a To-Do List in Java as a CLI tool.
*Currently WIP*

Made for [this Roadmap.sh](https://roadmap.sh/projects/task-tracker) project

## Current structure:
* Uses a `Task` class to represent a task
* `Command` interface is used to represent a single input command
* `Command`'s are produced by a `SimpleCommandFactory` class
* `JsonStorage` is used to write and read tasks from a JSON file (will create the file if it doesnt exist)
* `JsonStringParser` is used to parse a `Task` into JSON -ready string and vice versa

## AI Usage:
AI was used to perform code review and creation of Issues. Code was written entirely by me as well as (not so good) structure of the project
