# Affirmation App

A Java Swing desktop app that gives you a personal affirmation. Enter your name, pick a topic, and the app picks a random affirmation from a library of 1,400 and shows it to you by name.

![Affirmation App screenshot](demo.mp4)

## Features

- Four topics, each with its own library of affirmations:

| Topic | Affirmations |
| --- | --- |
| Self-Confidence | 500 |
| Growth | 500 |
| Gratitude | 200 |
| Peace | 201 |

- A random affirmation every time, so repeat visits feel different
- Personalized message: "*Your name*, repeat after me: …"
- Affirmations live in plain text files, one per line, so new ones can be added without touching the code

## How it's built

- **Abstraction:** `Topic` is an abstract class with one method, `affirm()`.
- **Inheritance and polymorphism:** `sConfidence`, `Growth`, `Gratitude` and `Peace` each extend `Topic`. The View Affirmation button creates the selected topic as a `Topic` reference and calls `affirm()`.
- **File I/O:** each topic reads its text file with `Files.readAllLines()` and picks a line with `java.util.Random`. If a file can't be read, the app shows an error message instead of crashing.

```
Main.java             Entry point: opens the app window
affVisual.java        Swing UI: name field, topic dropdown, View Affirmation button
Topic.java            Abstract base class
sConfidence.java  Growth.java  Gratitude.java  Peace.java   One class per topic
affirmations/         One text file per topic (confidence, growth, gratitude, peace)
```

## Run it

Requires Java 8 or newer. Run it from the project folder so the app can find the `affirmations/` folder.

```bash
git clone https://github.com/J344codez/Affirmation-App.git
cd Affirmation-App
javac *.java
java Main
```

Or open the folder in IntelliJ IDEA and run `Main`, with the working directory set to the project folder.
## Built with

Java, Swing, IntelliJ IDEA
