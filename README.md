The objective of this project is to design and implement a Library Management System using Java and Object-Oriented Programming (OOP) principles. 
The system manages books and users, supports book issuing and returning, and demonstrates how OOP concepts can be applied in real-world applications.
Tools & Technologies
Programming Language: Java (JDK 8 or above)
IDE/Editor: Eclipse IDE
Data Structure: ArrayList for storing books and users
Execution: Console-based (CLI)


Project Description
The Library Management System is a menu-driven console application that allows users to manage a collection of books and registered users. 
It provides the following core functionalities:
Add Book → Add new books to the library.
View Books → Display all available and issued books.
Add User → Register new users.
View Users → Display all registered users.
Issue Book → Issue a book to a user (only if the book is not already issued).
Return Book → Return a previously issued book.
Exit → Close the application.
The project uses multiple classes (Book, User, Library, and LibraryApp) to separate responsibilities and maintain modular design.


OOP Concepts Used
Class & Object → Book, User, Library, and LibraryApp are modeled as classes. Objects are created for each book and user.
Encapsulation → Book and User fields are private, with controlled access via getters/setters.
Abstraction → Internal details (like ArrayList storage) are hidden; users interact only through high-level methods (e.g., addBook(), issueBook()).
Polymorphism → Overriding of toString() in Book and User classes.
Association → A Library “has” Books and Users (has-a relationship).

Key Features
Separate classes for different entities (Book, User, Library).
Ensures a book cannot be issued twice at the same time.
Validates user and book existence before issuing or returning.
Menu-driven interface for user-friendly operation.  
Extendable structure (easy to add new features like due dates, fines, etc.).
