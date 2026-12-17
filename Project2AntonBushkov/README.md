Project2AntonBushkov

Exercise 16, Task 2. A small REST API for products, made with Spring Boot.

Technologies: Java 21, Spring Boot, Spring Web, Spring Data JPA, H2 (in-memory database), springdoc / Swagger UI, DevTools.

How the code is split:

product/api - ProductController and the request / response classes
product/service - ProductService with the main logic
product/repository - ProductRepository (JPA) and OldProductRepository (first version with a HashMap)
product/domain - Product entity, saved in the "products" table
product/support - mapper, exception supplier and the @ControllerAdvice for errors
shared/api/response - ErrorMessageResponse used for error messages

What the API can do:

Add a product - POST /api/v1/products, body {"name": "one"}, answer 201
Get one product - GET /api/v1/products/{id}
Get all products - GET /api/v1/products
Change product name - PUT /api/v1/products/{id}, body {"name": "twoAfterUpdate", "id": 2}
Remove a product - DELETE /api/v1/products/{id}, answer 204

If there is no product with this id, GET, PUT and DELETE answer 404 and {"message": "Product with id 99 was not found"}.

Starting the project:

Open the folder in IntelliJ and run Project2AntonBushkovApplication. After that these pages work:
localhost:8080/swagger-ui/index.html - Swagger
localhost:8080/v3/api-docs - API description in JSON
localhost:8080/console - H2 console, JDBC URL jdbc:h2:mem:testdb, user sa, empty password

The database is in memory, so after a restart it is empty again.

Answer to the question from the exercise (empty ProductRepository):

There is no code inside ProductRepository, but it extends JpaRepository<Product, Long>. JpaRepository already has methods like save, findById, findAll, delete and deleteById. Spring Data JPA makes the implementation of this interface by itself when the application starts and puts it in the Spring context, so ProductService can use it like a normal bean.

Screenshots (I added products one, two, three, four, five, changed 2 and removed 4, like in the exercise):

Swagger UI
![Swagger UI](screenshots/1-swagger-ui.png)

POST - add product
![POST](screenshots/2-create-product.png)

GET - product with id 1
![GET](screenshots/3-get-product.png)

GET - product that does not exist (404)
![404](screenshots/4-product-not-found.png)

PUT - change product 2
![PUT](screenshots/5-update-product.png)

DELETE - remove product 4
![DELETE](screenshots/6-delete-product.png)

GET - all products
![GET all](screenshots/7-get-all-products.png)

/v3/api-docs
![api-docs](screenshots/8-api-docs.png)

H2 console - PRODUCTS table
![H2 table](screenshots/9-h2-products-table.png)

H2 console - SELECT * FROM PRODUCTS
![H2 select](screenshots/10-h2-select.png)
