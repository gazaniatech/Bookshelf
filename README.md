# Bookshelf Android Application

## Project Overview
The Bookshelf application is a native Android application designed to manage a personal library of books. This project was developed to fulfill the specific requirements of the provided task brief, implementing full Create, Read, Update, and Delete (CRUD) operations backed by a local SQLite database. 

## Core Features
The application includes the following required functionalities:
*   **Add:** Insert new books into the database.
*   **Display:** View a complete list of all stored books.
*   **Update:** Modify the details of an existing book.
*   **Delete:** Remove a book from the database. This action is protected by a confirmation `AlertDialog` to prevent accidental data loss.
*   **Search:** Filter the list of books by title.
*   **Total Count:** A dynamic display showing the total number of books currently in the library.

## Input Validation Rules
To maintain data integrity, the application enforces the following rules:
*   No empty fields are permitted when adding or editing a book.
*   The publication year must be a number between 1000 and the current calendar year.

## Tech Stack
*   **Language:** Java
*   **Platform:** Android SDK (Minimum SDK: API 24)
*   **Architecture:** Standard Android Activity lifecycle
*   **Database:** Room Persistence Library (an abstraction layer over SQLite)
*   **UI Components:** XML Layouts, RecyclerView, ConstraintLayout, LinearLayout
*   **Build System:** Gradle (Kotlin DSL)

