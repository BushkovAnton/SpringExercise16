# Exercise 16 – First two Spring Framework apps

Two Maven projects (Spring Boot 4.2.0, Java 21):

- `first-project-java-spring` – Task 1 (controller, @ResponseBody, Thymeleaf view)
- `First-Rest-Api-Spring` – Task 2.A–2.H (REST API, Swagger, exceptions, PUT/GET all/DELETE, H2 + JPA)

## Opening in IntelliJ

1. File → Open → select the project folder (e.g. `First-Rest-Api-Spring`) → Open as Project.
2. If dependencies are not picked up: right-click `pom.xml` → Maven → Reload project.
3. File → Project Structure → SDK: pick JDK 21 or newer.
4. Run the `...Application` class (green ▶ next to `main`).

## Task 1 – try it

- http://localhost:8080/ → `Hello Vistula. This task uses spring controller`
- http://localhost:8080/greeting?name=Vistula → "Hello, Vistula!", "Hello Vistula. This is a page using spring and thymeleaf", and the Vistula logo

`HelloController` is a `@Controller`, so a returned String means a view name. `hello()` has
`@ResponseBody`, so its String goes straight into the response body. `greeting()` does not, so
`"greeting"` resolves to `templates/greeting.html`.

## Task 2 – try it

| Method | URL | Body | Result |
|---|---|---|---|
| POST | `/api/v1/products` | `{"name":"Laptop"}` | 201 `{"id":1,"name":"Laptop"}` |
| GET | `/api/v1/products/1` | – | 200 |
| GET | `/api/v1/products/999` | – | 404 `{"message":"Product with 999 not found"}` |
| PUT | `/api/v1/products/1` | `{"name":"Gaming Laptop","id":1}` | 200 |
| GET | `/api/v1/products` | – | 200, list |
| DELETE | `/api/v1/products/1` | – | 204 |

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 console: http://localhost:8080/console. Set JDBC URL to `jdbc:h2:mem:testdb`, user `sa`, empty password.
  Then `SELECT * FROM PRODUCTS;`

`OldProductRepository` is the HashMap version from tasks 2.A–2.F, kept as the slides suggest.

## Answer to slide 62

`ProductRepository` is an empty interface, yet `ProductService` calls `save`, `findById`, `findAll`
and `deleteById` on it. This works because:

1. The methods are not missing. They are inherited. `JpaRepository<Product, Long>` extends
   `ListCrudRepository`/`CrudRepository`, which declare `save`, `findById`, `findAll`, `deleteById`
   and more, typed with `Product` and `Long`. So the code compiles.
2. At runtime, Spring Data JPA finds interfaces that extend `Repository`. For each one it creates a
   proxy bean backed by `SimpleJpaRepository`, which implements those methods with the JPA
   `EntityManager` (Hibernate). That bean is injected into `ProductService` through the
   constructor. We never write the implementation ourselves.
