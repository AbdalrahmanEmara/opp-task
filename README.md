# OOP Chat System

A console-based chat system built in Java using Object-Oriented Programming principles.

## Features

- **Create Users** – Add Regular or Admin users to the system
- **Send Messages** – Send a message from one user to another
- **View Messages** – View all messages received by a specific user
- **Broadcast Message** – Admin users can send a message to all users at once
- **Delete Message** – Remove a message by its ID

## OOP Concepts Used

| Concept         | Implementation                                     |
|-----------------|---------------------------------------------------|
| Encapsulation   | Private fields with public getters in all classes  |
| Inheritance     | `AdminUser` and `RegularUser` extend `User`        |
| Polymorphism    | `displayInfo()` is overridden in each subclass     |
| Abstraction     | `User` is an abstract class                        |
| ArrayList       | Used to store users and messages dynamically       |

## Class Diagram

```
        ┌──────────────┐
        │   User       │  (abstract)
        │──────────────│
        │ - name       │
        │ - role       │
        │──────────────│
        │ + getName()  │
        │ + getRole()  │
        │ + displayInfo()│ (abstract)
        └──────┬───────┘
               │
       ┌───────┴────────┐
       │                 │
┌──────┴──────┐  ┌───────┴──────┐
│ RegularUser │  │  AdminUser   │
│─────────────│  │──────────────│
│ displayInfo()│ │ displayInfo()│
└─────────────┘  └──────────────┘

┌──────────────┐     ┌──────────────────┐
│   Message    │     │   ChatSystem     │
│──────────────│     │──────────────────│
│ - id         │     │ - users          │
│ - senderName │     │ - messages       │
│ - receiverName│    │──────────────────│
│ - content    │     │ + addUser()      │
│──────────────│     │ + findUser()     │
│ + display()  │     │ + sendMessage()  │
│ + getId()    │     │ + broadcastMessage()│
│ + setContent()│    │ + getMessagesForUser()│
└──────────────┘     │ + deleteMessage()│
                     └──────────────────┘
```

## How to Compile and Run

```bash
# Compile all Java files
javac src/*.java -d out

# Run the program
java -cp out Main
```

## Example Usage

```
1 → Create User → "Ali" (Regular)
1 → Create User → "Sara" (Regular)
1 → Create User → "Admin1" (Admin)
2 → Send Message → Ali → Sara → "Hello"
3 → View Messages → Sara

Output:
  Sara received:
    [ID: 1] From Ali: Hello

4 → Broadcast Message → Admin1 → "Welcome everyone!"
3 → View Messages → Ali

Output:
  Ali received:
    [ID: 2] From Admin1: Welcome everyone!
```
