# MovieFlix Notification System

Name: Mohammed Ghassan Alnatour
ID: 202311192
Course: Software Development and Documentation Lab

## Design Pattern
This project uses the Observer Design Pattern.

MovieFlix implements MovieSubject and keeps track of subscribers for each movie genre (Thriller, Horror, Comedy). User implements MovieObserver so users can add or remove favorite genres at any time. Whenever a new movie is added to MovieFlix, only the users subscribed to that movie's genre get notified with the movie title and genre.

## UML Class Diagram
![UML Diagram](uml_diagram.png)

## How to Run
```bash
javac *.java
java MovieFlixApp
```
