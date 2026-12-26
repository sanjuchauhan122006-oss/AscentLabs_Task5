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

## How to Run

1. Install Java JDK on your system.
2. Open the project folder in Visual Studio Code.
3. Open ReportCardGenerator.java.
4. Click the Run button.
5. Select Option 1 to enter student names and marks.
6. View the generated report cards in the terminal.
7. The program automatically generates marks.txt
   and report.txt.
8. Select Option 2 to generate reports from the
   existing marks file.

## Sample Run

```text
===== REPORT CARD GENERATOR =====
1. Enter student details
2. Generate report from existing file
Enter choice: 1
Enter number of students: 2

Student 1
Enter name: SANJU
Enter subject 1 marks: 95
Enter subject 2 marks: 98
Enter subject 3 marks: 99

Student 2
Enter name: RONIT
Enter subject 1 marks: 89
Enter subject 2 marks: 45
Enter subject 3 marks: 67

===== STUDENT REPORT =====
Student: SANJU
Total Marks: 292/300
Percentage: 97.33%
Grade: A+

Student: RONIT
Total Marks: 201/300
Percentage: 67.00%
Grade: C

Report saved successfully!
```

## Reflection

I developed a Report Card Generator using Java
File Handling and Exception Handling.

This task helped me understand Scanner, FileReader,
FileWriter, BufferedReader, try-catch blocks
and data processing.

Initially, I encountered a file-not-found error
because marks.txt did not exist. I resolved this
by using Option 1 to generate the input file before
selecting Option 2.

I also implemented automatic file generation,
menu-based execution and marks validation.

In the future, I would like to support a variable
number of subjects, improve input validation and
generate report cards in PDF format.

## Developed By

Sanju Chauhan