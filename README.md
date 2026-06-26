## Project Title
Text Editor Using Stack and Queue

## Objective
The objective of this project is to implement a simple text editor in Java using the Stack and Queue data structures. 
The program allows users to add text, remove text, undo changes, redo changes, and display the current text through 
a menu-driven interface.

## Features
- Add text
- Remove text
- Undo operation using Stack
- Redo operation using Queue
- Display current text
- Menu-driven user interface

## Data Structures Used
- *Stack:* Stores previous text states for the Undo operation.
- *Queue:* Stores text states for the Redo operation.
- *StringBuilder:* Efficiently stores and modifies text.

## Software Requirements
- Java JDK 8 or above
- Visual Studio Code (or any Java IDE)

## How to Run
1. Open the project in Visual Studio Code.
2. Save the source code as Main.java.
3. Compile the program:
   
   javac Main.java
   
4. Run the program:
   
   java Main
   

## Menu Options
1. Add Text
2. Remove Text
3. Undo
4. Redo
5. Display Text
6. Exit

## Sample Output


===== TEXT EDITOR =====
1. Add Text
2. Remove Text
3. Undo
4. Redo
5. Display Text
6. Exit

Enter your choice: 1
Enter text: Hello

Enter your choice: 5
Current Text:
Hello


## Project Structure


Practice-3/
│
└── Main.java


## Concepts Used
- Java Classes and Objects
- Stack
- Queue
- StringBuilder
- Loops
- Switch Case
- Methods
- Scanner Class

## Conclusion
This project demonstrates the practical implementation of Stack and Queue in Java by creating a simple text editor. The Stack is used to perform Undo operations, while the Queue stores Redo operations. It helps in understanding the real-world application of data structures in software development.
