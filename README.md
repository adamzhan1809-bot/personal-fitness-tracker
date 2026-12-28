# Personal Fitness Tracker

A console Java app that stores users and their workouts and lets you filter, search and sort them.

## Classes

- `WorkoutRoutine` - abstract class, a general workout
- `CardioWorkout`, `StrengthWorkout`, `YogaWorkout` - kinds of workouts
- `WorkoutPool` - data pool: filtering, searching, sorting
- `User` - a user with their own workouts
- `FitnessApp` - the app and the `main` method

## Requirements

| Requirement | Where |
|---|---|
| Data abstraction | abstract class `WorkoutRoutine` with `getCalories()` and `getType()` |
| Data pool | `WorkoutPool` |
| Filtering | `filterByType()`, `filterByMinCalories()` |
| Searching | `searchByName()`, `contains()` |
| Sorting | `sortByCalories()`, `sortByMinutes()`, `sortByName()` |
| Encapsulation | private fields, setters with checks, read-only lists from getters |
| Inheritance | the three workout classes extend `WorkoutRoutine` |
| Polymorphism | each workout counts `getCalories()` in its own way |
| `toString()`, `equals()`, `hashCode()` | `WorkoutRoutine`, its subclasses and `User` |

Calorie formulas are simplified for study purposes.

## Run

Run `FitnessApp.java` in your IDE, or:

```
javac -d out src/*.java
java -cp out FitnessApp
```
