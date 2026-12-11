# Pink Store Inventory Management System

A Java Swing desktop application for managing store inventory.

## Project status

**Source code is incomplete.** The Java code provided for this project ended partway through
`showLoginPage()`, immediately after the username and password form spacing statements.
The supplied portion has been preserved in `src/InventoryManagementSystem.java`.
The remaining methods and classes are needed before the project can compile and run.

## Features indicated by the supplied source

- Login screen
- Inventory table with product, quantity, unit, category, and status columns
- Search field and category filter
- Inventory summary counters
- Local text-file storage (`inventory_data.txt`)
- Low-stock threshold
- Notification-related configuration

These are indicated by the supplied code; not all features are complete in this archive.

## Requirements

- JDK 11 or newer (the source imports Java's `java.net.http` API)
- Any Java IDE, such as IntelliJ IDEA, Eclipse, or NetBeans

## Project structure

```text
Pink-Store-Inventory-Management-System/
├── src/
│   └── InventoryManagementSystem.java
├── inventory_data.txt
├── .gitignore
└── README.md
```

## How to complete the project

1. Add the remaining original Java code to `InventoryManagementSystem.java`.
2. Include the definitions for `InventoryArray` and any other custom classes used.
3. Make sure the class has a `main` method that starts the Swing application.
4. Compile and test the completed project.

## Default login values in the supplied source

- Username: `admin`
- Password: `1234`

Change these credentials before using the application beyond a classroom demonstration.
Do not commit real passwords, API tokens, or private notification topics to a public repository.

## Compile and run

After the missing source code has been added, compile from the project root:

```bash
javac -d out src/InventoryManagementSystem.java
java -cp out InventoryManagementSystem
```

If the project uses additional Java source files, compile all of them together or import
the project into your Java IDE.
