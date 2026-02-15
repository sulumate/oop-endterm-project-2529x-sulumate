[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/aJirqm7s)
# oop-endterm-project-2529

## Introduction

In this assignment, you are to build a command-line Java application that works with a relational database using JDBC.
The application models a simple relationship between actors and movies **actors has a role in a movie**.

The goal is to practice:

+ Object-Oriented Programming (OOP)
+ Working with relational databases using JDBC
+ Clean project structure
+ Graceful error handling

## Domain Model

Your application must work with the following entities:

1. **Actor**. Represents an Actor.
   Example attributes: `aid`, `firstname`, `lastname`, ...

2. **Movie**. Represents a Movie.
   Example attributes: `mid`, `title`, `year`, ...

3. **ActorMovie**. Represents the relationship "actor has a role in a movie".
   Each such relation connects one Actor to one Movie.
   Example attributes: `aid`, `mid`, ...

## Database Requirements

You must create and use a relational database with three tables:
+ `Actors`
+ `Movies`
+ `ActorMovie`

Rules:
+ Use primary keys
+ Use foreign keys for relationships
+ `ActorMovie` must reference both `Actors` and `Movies`
+ One Actor can write many Movies
+ One Movie can have many Actors
+ Use SQLite

## Application Requirements

Your application must support:

+ Actor Operations
    - Add a new Actor
    - View all Actors
    - Find an Actor by `aid`

+ Movie Operations
    - Add a new Movie
    - View all Movies
    - Find a Movie by `mid`

+ ActorMovie Operations
    - Add an Actor to a Movie
    - View all Movies written by a given Actor
    - View all Actors of a given Movie

## Project Structure (Required)

Your project must be nicely structured similar to the one in your lecture.

## User Interface

The application must be command-line based.

Example possible menu:

```
1. Add Actor
2. List Actors
3. Add Movie
4. List Movies
5. Add Actor to a Movie
...
0. Exit
```

Input must be read from the console.

## Time Constraint
This assignment is designed to be completed in ~2 hours.

## Deliverables

Your GitHub repository must contain:

+ Java source code.
+ Java source code that initializes the tables of the database.
+ This `README.md`
+ Clear commit history with a commit for every small logical step with a short commit message.
+ Applications with a single commit in the end will be penalized.
+ Do not submit `.class` files, database files, and any other files except for the source code.
+ Your program should compile without errors.

## Grading Rubrics

#### Level 1 (3 points = 25%):

+ Commands like add/list/remove Actors/Movies.
+ Classes for each entity, classes for database access, user interface.

#### Level 2 (3 points = 25%)

+ Add/remove/list ActorMovies.

#### Level 3 (3 points = 25)
+ List all Actors who played in a Movie.
+ List all Movies of an Actor.
+ Output the number of movies an Actor played in.

#### Level 4 (3 points = 25%)
+ Come up with your own 3 useful and unique commands. For example, you may create an additional command for each previous level.

Total is **12 points = 100%**.

## Summary

Describe here what you've done and specify your expected grade according to the rubrics above.

#### Level 1
+ [x] Add Actor
+ [x] List all Actors
+ [ ] Remove Actor
+ [ ] Add Movie
+ [ ] List all Movies
+ [ ] Remove Movie

#### Level 2
#### Level 3
#### Level 4
