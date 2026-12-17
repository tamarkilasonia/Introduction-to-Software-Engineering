# Introduction to Software Engineering

Assignments for the course Introduction to Software Engineering (Walter Tichy), solved by Tamar Kilasonia.

| Assignment | Topics | Completed | Solution |
| --- | --- | --- | --- |
| [Assignment 10](Assignment-10/) | Design patterns, JUnit 5, Git | December 17, 2026 | [PDF](Assignment-10/Assignment_10_Tamar_Kilasonia.pdf) |
| [Assignment 9](Assignment-09/) | Black-box testing, white-box testing, code review | December 11, 2026 | [PDF](Assignment-09/Assignment_9_Tamar_Kilasonia.pdf) |

## Repository structure

```
Introduction-to-Software-Engineering/
├── README.md
├── Assignment-09/
│   ├── README.md
│   └── Assignment_9_Tamar_Kilasonia.pdf
└── Assignment-10/
    ├── README.md                         all answers as text
    ├── Assignment_10_Tamar_Kilasonia.pdf submitted solution
    ├── crossword_solution.png            Problem 1
    ├── junit/                            Problem 2 (Maven project)
    │   ├── pom.xml
    │   └── src/
    │       ├── main/java/SortedIntegerList.java
    │       └── test/java/ListTest.java
    └── git/
        └── commands.sh                   Problem 3
```

## Running the JUnit tests

Requires Java 17 or newer and Maven.

```bash
cd Assignment-10/junit
mvn test
```
