# Quiz Application with Timer

## 📌 Project Overview

The **Quiz Application with Timer** is a Java-based console application developed using Object-Oriented Programming (OOP) concepts. It allows users to take a multiple-choice quiz where each question has a limited time to answer. The application automatically calculates the score, tracks answered and skipped questions, and displays a detailed result summary at the end.

This project demonstrates the practical implementation of Java fundamentals such as classes, objects, encapsulation, abstraction, modularity, collections, exception handling, and timers.

---

# Objectives

* Develop a Java-based Quiz Application.
* Implement a timer for each question.
* Evaluate user performance automatically.
* Apply Object-Oriented Programming concepts.
* Provide a user-friendly console interface.

---

# Features

### ✅ Multiple Choice Questions

* Store questions with four options.
* Maintain the correct answer for each question.

### ✅ Timer

* Countdown timer for every question.
* Automatically moves to the next question when time expires.

### ✅ Navigation

* Next Question
* Previous Question
* Skip Question
* Finish Quiz
* Change previously selected answers before final submission.

### ✅ Score Calculation

* Calculates total correct answers.
* Calculates wrong answers.
* Calculates skipped questions.
* Displays percentage.

### ✅ Result Summary

* Total Questions
* Correct Answers
* Wrong Answers
* Skipped Questions
* Final Score
* Percentage
* Grade
* Answer Review

### ✅ Progress Tracking

* Shows current question number.
* Displays quiz completion percentage.
* Tracks Answered, Skipped, and Unanswered questions.

### ✅ Randomization (Optional)

* Shuffle questions.
* Shuffle options.

---

# Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Collections (ArrayList)
* Scanner
* Timer / TimerTask
* Exception Handling

---

# OOP Concepts Used

### 1. Encapsulation

Private data members with public getters and setters.

Example:

* Question class
* User class

---

### 2. Abstraction

Separate quiz logic from user interaction.

Example:

* TimerManager
* Quiz

---

### 3. Inheritance *(Optional Extension)*

Can be used for different quiz types.

Example:

* BasicQuiz
* TimedQuiz

---

### 4. Polymorphism *(Optional Extension)*

Method overriding for customized quiz behavior.

---

### 5. Modularity

The project is divided into independent classes.

Each class performs only one specific responsibility.

---

# Project Structure

```text
QuizApplication/
│
├── src/
│   ├── Main.java
│   ├── Quiz.java
│   ├── Question.java
│   ├── QuestionBank.java
│   ├── TimerManager.java
│   ├── User.java
│   ├── UserAnswer.java
│   └── Result.java
│
├── README.md
└── screenshots/
```

---

# Class Description

## Main.java

* Program entry point.
* Starts the quiz.

---

## Quiz.java

* Controls the quiz flow.
* Displays questions.
* Handles navigation.
* Calls timer.
* Calculates score.

---

## Question.java

Stores:

* Question
* Options
* Correct Answer

---

## QuestionBank.java

Stores all quiz questions.

Responsible for:

* Adding questions
* Returning questions
* Randomizing questions (optional)

---

## TimerManager.java

Responsible for:

* Countdown timer
* Auto-submit
* Auto-next question

---

## User.java

Stores:

* User Name
* Score
* Attempted Questions

---

## UserAnswer.java

Stores:

* Selected Option
* Time Taken
* Answer Status

---

## Result.java

Displays:

* Final Score
* Correct Answers
* Wrong Answers
* Skipped Questions
* Percentage
* Grade
* Answer Review

---

# Quiz Flow

```text
Start Application
        │
        ▼
Enter User Name
        │
        ▼
Load Questions
        │
        ▼
Display Question
        │
        ▼
Start Timer
        │
        ▼
User Selects Answer
        │
        ▼
Submit / Next / Previous / Skip
        │
        ▼
Repeat Until Last Question
        │
        ▼
Calculate Score
        │
        ▼
Display Result Summary
        │
        ▼
End
```

---

# Navigation Options

```text
1. Submit Answer
2. Next Question
3. Previous Question
4. Skip Question
5. Finish Quiz
```

---

# Timer Rules

* Every question has **15 seconds**.
* If time expires:

  * Answer is marked as **Not Attempted**.
  * Application automatically opens the next question.
* Timer resets for every new question.

---

# Evaluation Criteria

| Action         | Marks |
| -------------- | ----- |
| Correct Answer | +1    |
| Wrong Answer   | 0     |
| Skipped        | 0     |

---

# Sample Output

```text
====================================
      QUIZ APPLICATION
====================================

Enter Your Name:
Ravi

Welcome Ravi!

Question 1/10

Which keyword is used to inherit a class?

A. extends
B. implement
C. import
D. super

Time Left: 15 sec

Choose Option:
A

1. Submit
2. Next
3. Previous
4. Skip
5. Finish
```

---

# Result Screen

```text
====================================
          QUIZ RESULT
====================================

Name : Ravi

Total Questions : 10

Correct : 8

Wrong : 1

Skipped : 1

Score : 8/10

Percentage : 80%

Grade : A

Excellent!
```

---

# Future Enhancements

* GUI using Java Swing
* Login & Registration
* Database Integration (MySQL)
* High Score System
* Admin Panel
* Online Quiz Mode
* Categories (Java, C++, Python, Aptitude)
* Negative Marking
* Leaderboard
* Question Import from File
* PDF Result Generation

---

# Advantages

* Easy to use
* Modular design
* Reusable code
* Easy maintenance
* Demonstrates OOP concepts
* Suitable for academic projects

---

# Limitations

* Console-based interface
* Questions are stored in code
* Single-user application
* No database integration

---

# Conclusion

The **Quiz Application with Timer** is an excellent Java mini-project that demonstrates the implementation of Object-Oriented Programming concepts in a real-world scenario. It provides an interactive quiz environment with a countdown timer, navigation controls, automatic score calculation, and a comprehensive result summary. The modular architecture makes the project easy to understand, maintain, and extend with advanced features such as GUI, database connectivity, authentication, and online quiz functionality.
