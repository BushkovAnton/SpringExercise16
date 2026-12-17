Project1AntonBushkov

My first Spring Boot application (Exercise 16, Task 1).

It uses Spring Web, Thymeleaf and Lombok.

Pages:

GET / - returns a text straight from the controller (@ResponseBody)

GET /greeting?name=Vistula - returns the greeting.html view with the name from the link and the Vistula logo

How to run:

Run Project1AntonBushkovApplication and open:

localhost:8080

localhost:8080/greeting?name=Vistula

What @ResponseBody does:

HelloController is a @Controller, so a returned String is normally the name of a view. With @ResponseBody the String is sent directly in the HTTP response, which is why / shows plain text and /greeting shows the HTML page.

Screenshots:

![Hello](screenshots/hello.png)
![Greeting](screenshots/greeting.png)
