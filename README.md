# Task 5 - Report Card Generator

This project is part of my Java Programming Internship at Ascent Labs.

## About the Project

The Report Card Generator is a Java-based application that accepts student names and marks, calculates total marks, percentages and grades, and generates report cards using file handling.

## Features

- Accept student details through user input.
- Automatically create a student marks file.
- Read student details from an existing file.
- Calculate total marks, percentages and grades.
- Generate and save report cards.
- Handle missing files and invalid numeric inputs.
- Validate marks between 0 and 100.

## Concepts Used and Their Implementation

### 1. Scanner Class
Used to accept student names, marks and menu choices from the user.

### 2. FileWriter
Used to store student details in marks.txt and save generated report cards in report.txt.

### 3. FileReader
Used to open and read the existing marks file.

### 4. BufferedReader
Used to efficiently read student records line by line.

### 5. Exception Handling
Used try-catch blocks to handle errors without abruptly terminating the program.

- FileNotFoundException: Handles missing files.
- NumberFormatException: Handles invalid numeric inputs.
- IOException: Handles file-related errors.

### 6. String Arrays and split()
Used to separate comma-separated student names and marks into individual values.

### 7. Integer.parseInt()
Used to convert marks from string format into integer values.

### 8. Loops
Used for loops to accept multiple student details and a while loop to read records from the file.

### 9. Conditional Statements
Used to validate marks, process menu choices and assign grades based on percentages.

### 10. Methods
The calculateGrade() method separates grading logic from the main program and improves readability.

### 11. Try-with-resources
Used to automatically close file readers and writers after processing.

### 12. Finally Block
Used to close the Scanner after program execution.

## Files Used

- ReportCardGenerator.java - Main Java program.
- marks.txt - Stores student names and marks.
- report.txt - Stores generated report cards.

## Tools Used

- Java
- Visual Studio Code
- Git and GitHub

## Testing and Debugging

Initially, the program displayed a file-not-found message because the input file did not exist. I resolved this by using the student input option to generate marks.txt before reading the existing file.

Both menu options were tested successfully.

## What I Learned

Through this task, I improved my understanding of Java File Handling, Exception Handling, input validation and data processing.

## Future Improvements

- Support a variable number of subjects.
- Allow users to update existing student records.
- Generate report cards in PDF format.
- Improve handling of invalid user input.

## Developed By

Sanju Chauhan