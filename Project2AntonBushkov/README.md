Project2AntonBushkov

My first REST API in Spring Boot (Exercise 16, Task 2).

It uses Spring Web, Spring Data JPA, H2 Database, Spring Boot DevTools and Swagger.

Endpoints:

POST /api/v1/products - create a product (201 Created)

GET /api/v1/products/{id} - find a product by id

GET /api/v1/products - find all products

PUT /api/v1/products/{id} - update a product

DELETE /api/v1/products/{id} - delete a product (204 No Content)

When the product with the given id does not exist, the API returns 404 with a message, for example "Product with 99 not found".

How to run:

Run Project2AntonBushkovApplication and open:

Swagger: localhost:8080/swagger-ui/index.html

API docs: localhost:8080/v3/api-docs

H2 console: localhost:8080/console (JDBC URL: jdbc:h2:mem:testdb, user: sa, no password)

Why does the empty ProductRepository work?

ProductRepository is an interface that extends JpaRepository<Product, Long>. JpaRepository already declares save, findById, findAll and deleteById, and when the application starts Spring Data JPA generates a class that implements them, so ProductService can use these methods without any code in ProductRepository.

Screenshots:

![Swagger](screenshots/swagger.png)
![POST](screenshots/post.png)
![GET](screenshots/get.png)
![404](screenshots/not-found.png)
![PUT](screenshots/put.png)
![DELETE](screenshots/delete.png)
![GET all](screenshots/get-all.png)
![api-docs](screenshots/api-docs.png)
![H2 table](screenshots/h2-table.png)
![H2 select](screenshots/h2-select.png)
