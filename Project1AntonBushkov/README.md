Project1AntonBushkov

Exercise 16, Task 1. My first Spring Boot project.

Technologies: Java 21, Spring Boot, Spring Web, Thymeleaf, Lombok.

What is inside:

HelloController with two methods:
"/" - has @ResponseBody, so the text "Hello Vistula. This task uses spring controller" goes straight to the browser
"/greeting" - puts the name from the link into the Model and returns the greeting.html Thymeleaf template

greeting.html shows "Hello, <name>!", a short text and the Vistula logo from static/images.

Starting the project:

Run Project1AntonBushkovApplication in IntelliJ and open:
localhost:8080
localhost:8080/greeting?name=Vistula (without name it says "Hello, World!")

Screenshots:

Controller with @ResponseBody
![Controller](screenshots/1-controller.png)

Thymeleaf page
![Greeting page](screenshots/2-greeting-page.png)
