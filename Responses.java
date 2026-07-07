public class Responses {

    public static String getResponse(String message) {

        message = message.toLowerCase().trim();

        switch (message) {

            case "hi":
            case "hello":
            case "hii":
                return "Hello! Welcome to the Education AI ChatBot.";

            case "how are you":
                return "I'm doing great! How can I help you?";

            case "who are you":
                return "I am an Education AI ChatBot.";

            case "what is education":
                return "Education is the process of acquiring knowledge, skills, values, and habits.";

            case "what is java":
                return "Java is an object-oriented programming language.";

            case "what is python":
                return "Python is a high-level programming language.";

            case "what is c":
                return "C is a procedural programming language.";

            case "what is c++":
                return "C++ is an object-oriented programming language.";

            case "what is html":
                return "HTML is used to create web pages.";

            case "what is css":
                return "CSS is used to style web pages.";

            case "what is javascript":
                return "JavaScript is used to make websites interactive.";

            case "what is sql":
                return "SQL is used to manage databases.";

            case "what is database":
                return "A database stores and organizes data.";

            case "what is dbms":
                return "DBMS stands for Database Management System.";

            case "what is oops":
                return "OOPS stands for Object-Oriented Programming System.";

            case "what is object":
                return "An object is an instance of a class.";

            case "what is class":
                return "A class is a blueprint for creating objects.";

            case "what is constructor":
                return "A constructor initializes objects.";

            case "what is inheritance":
                return "Inheritance allows one class to acquire properties of another.";

            case "what is polymorphism":
                return "Polymorphism allows methods to perform different tasks.";

            case "what is encapsulation":
                return "Encapsulation binds data and methods together.";

            case "what is abstraction":
                return "Abstraction hides implementation details.";

            case "what is array":
                return "An array stores multiple values of the same type.";

            case "what is arraylist":
                return "ArrayList is a dynamic array in Java.";

            case "what is loop":
                return "A loop repeats a block of code.";

            case "what is for loop":
                return "A for loop executes a block a fixed number of times.";

            case "what is while loop":
                return "A while loop executes while a condition is true.";

            case "what is scanner":
                return "Scanner is used to take user input in Java.";

            case "what is exception":
                return "An exception is a runtime error.";

            case "what is file handling":
                return "File handling is reading and writing files.";

            case "what is git":
                return "Git is a version control system.";

            case "what is github":
                return "GitHub is a cloud platform for Git repositories.";

            case "what is ai":
                return "AI stands for Artificial Intelligence.";

            case "what is machine learning":
                return "Machine Learning enables computers to learn from data.";

            case "what is deep learning":
                return "Deep Learning uses neural networks.";

            case "what is cloud computing":
                return "Cloud computing provides services over the internet.";

            case "what is aws":
                return "AWS is Amazon Web Services.";

            case "what is azure":
                return "Azure is Microsoft's cloud platform.";

            case "what is gcp":
                return "GCP stands for Google Cloud Platform.";

            case "what is devops":
                return "DevOps combines development and operations.";

            case "what is docker":
                return "Docker is a containerization platform.";

            case "what is kubernetes":
                return "Kubernetes manages containers.";

            case "what is api":
                return "API allows applications to communicate.";

            case "what is operating system":
                return "An operating system manages computer resources.";

            case "what is linux":
                return "Linux is an open-source operating system.";

            case "what is windows":
                return "Windows is an operating system developed by Microsoft.";

            case "what is cpu":
                return "CPU is the brain of the computer.";

            case "what is ram":
                return "RAM is temporary memory used while programs run.";

            case "what is rom":
                return "ROM stores permanent instructions.";

            case "what is compiler":
                return "A compiler converts source code into machine code.";

            case "what is interpreter":
                return "An interpreter executes code line by line.";

            case "bye":
                return "Goodbye! Happy Learning.";

            default:
                return "Sorry, I don't know the answer. Please ask another education-related question.";
        }
    }
}