Project1AntonBushkov

Exercise 16, Task 1. My first Spring Boot project.

Technologies: Java 21, Spring Boot, Spring Web, Thymeleaf, Lombok.

What is inside:

HelloController with two methods:
"/" - has @ResponseBody, so the text "Hello Vistula. This task uses spring controller" goes straight to the browser
"/greeting" - puts the name from the link into the Model and returns the greeting.html Thymeleaf template

greeting.html shows "Hello, <name>!", a short text about the BMW E63 and a photo of the car from static/images.

Starting the project:

Run Project1AntonBushkovApplication in IntelliJ and open:
localhost:8080
localhost:8080/greeting?name=BMW E63 (without name it says "Hello, World!")

Screenshots:

Controller with @ResponseBody
![Controller](screenshots/1-controller.png)

Thymeleaf page about the BMW E63
![Greeting page](screenshots/2-greeting-page.png)

The BMW E63 photo is from Wikimedia Commons ("2008 BMW 650i (E63 MY08) coupe (2015-07-16) 01.jpg"), public domain.
