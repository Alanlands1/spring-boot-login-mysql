# Spring Boot Login and Registration with MySQL

The code from the Alan Lands video: your own login page, a register page, users saved in MySQL, and scrambled (BCrypt) passwords.

Spring Boot 4.2.0 · Java 17 · Spring Security · Thymeleaf · Spring Data JPA · MySQL

**Part 2** (roles and an admin page that only the admin can open) is on the [`part-2` branch](https://github.com/Alanlands1/spring-boot-login-mysql/tree/part-2) · [video](https://youtu.be/pgeZNOB7avY).

## Run it

1. Start MySQL (XAMPP works).
2. Check the username and password in `src/main/resources/application.properties`. They are set to the XAMPP defaults: `root` and an empty password. The `login_app` database is created for you.
3. Run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
4. Open http://localhost:8080, register a user, then log in.

## What each file is for

| File | Used for |
|---|---|
| `SecurityConfig` | which pages are open, which are locked, and the password encoder |
| `PageController` | picks the page to show, and saves new users |
| `AppUser` | one user = one row in the table |
| `UserRepository` | saves and finds users |
| `LoginService` | gives Spring Security the user who is logging in |
| `templates/*.html` | home, login and register pages |
| `static/style.css` | how the pages look |

## If it doesn't work

| You see | Fix |
|---|---|
| "Redirected you too many times" | Add `"/login"` to the open list in `SecurityConfig` |
| Only the word `login` on the page | Use `@Controller`, not `@RestController` |
| The page has no style | Add `"/style.css"` to the open list; the file goes in `static` |
| 500 after login, "no default password encoder" | Add the `passwordEncoder` method, delete the old user, register again |
| `User.withUsername` is red | Import `org.springframework.security.core.userdetails.User` |
| Right password, but "Wrong username or password" | That user was saved before the encoder: delete it and register again |

This is a learning project. Before you put it online, use a real database password and limit login attempts.
