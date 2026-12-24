# Spring Boot Login, Part 2: Roles and an Admin Page

The code from the Alan Lands video [Spring Boot Role Based Authorization in 11 Min](https://youtu.be/pgeZNOB7avY): every user gets a role, the owner gets an admin page, and Spring Security locks that page so only the admin can open it.

Spring Boot 4.2.0 · Java 17 · Spring Security · Thymeleaf · Spring Data JPA · MySQL

- **Following along with the video?** Start from Part 1's code: the [`main` branch](https://github.com/Alanlands1/spring-boot-login-mysql/tree/main) ([download it as a ZIP](https://github.com/Alanlands1/spring-boot-login-mysql/archive/refs/heads/main.zip)). The lines the video tells you to copy are just below.
- **Want the finished code?** It is this branch, `part-2` ([download it as a ZIP](https://github.com/Alanlands1/spring-boot-login-mysql/archive/refs/heads/part-2.zip)).

## Lines to copy

**`templates/admin.html`**: the starting lines (Step 5)

```html
<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Owner page</title>
    <link rel="stylesheet" th:href="@{/style.css}">
</head>
<body>
<main class="wide">
</main>
</body>
</html>
```

**`templates/error/403.html`**: the starting lines (Step 9)

```html
<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Not allowed</title>
    <link rel="stylesheet" th:href="@{/style.css}">
</head>
<body>
<main>
</main>
</body>
</html>
```

**`static/style.css`**: add these at the end, so the table looks like the one in the video

```css
.wide { width: min(640px, 92vw); }
table { width: 100%; border-collapse: collapse; margin-bottom: 18px; }
th, td { padding: 10px 8px; text-align: left; border-bottom: 1px solid #ece4d6; }
td button { width: auto; margin: 0; padding: 8px 14px; background: #b3402f; }
```

**XAMPP on a new Mac**: if the XAMPP window does not open, start it from Terminal (Step 1)

```
sudo /Applications/XAMPP/xamppfiles/xampp start
```

## Run the finished code

1. Start MySQL (XAMPP works).
2. Check the username and password in `src/main/resources/application.properties`. They are set to the XAMPP defaults: `root` and an empty password. The `login_app` database is created for you.
3. Run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`).
4. Open http://localhost:8080 and register two users.
5. Make one of them the admin: open http://localhost/phpmyadmin, then `login_app`, then the `app_user` table, and change that user's `role` to `ADMIN` (capital letters).
6. Log out and log in again. The admin sees the "Owner page" link. The other user gets "Not allowed" at http://localhost:8080/admin.

## What changed from Part 1

| File | What is new |
|---|---|
| `AppUser` | a `role` field: every new user is a `USER` |
| `LoginService` | tells Spring Security the user's role: `.roles(user.getRole())` |
| `PageController` | `/admin` lists every user, `/admin/delete/{id}` deletes one |
| `templates/admin.html` | the owner page: a table of users with a Delete button |
| `templates/home.html` | the "Owner page" link, shown only to an admin: `sec:authorize="hasRole('ADMIN')"` |
| `SecurityConfig` | the lock: `.requestMatchers("/admin/**").hasRole("ADMIN")` |
| `templates/error/403.html` | our own "Not allowed" page |

Hiding the link does not lock the page. The line in `SecurityConfig` does.

## If it doesn't work

| You see | Fix |
|---|---|
| A normal user still opens `/admin` | The `requestMatchers("/admin/**").hasRole("ADMIN")` line is missing, or the app was not restarted |
| The app does not start: "Can't configure requestMatchers after anyRequest" | Move the admin line above `.anyRequest()` |
| Right password, but "Wrong username or password" | The role in the table starts with `ROLE_`. Write only `ADMIN` |
| The admin gets "Not allowed" | The role is in small letters, or it was changed while logged in. Write `ADMIN`, then log out and log in |
| Old users have an empty role | They signed up before the column existed. Set `USER` or `ADMIN` in the table |
| "Whitelabel Error Page ... 403" | The page must be `templates/error/403.html` (folder `error`, name `403`) |
| The XAMPP window does not open on a new Mac | Use the Terminal line above |

Problems from Part 1 (too many redirects, no style, "no default password encoder") are in the [`main` branch README](https://github.com/Alanlands1/spring-boot-login-mysql/tree/main#if-it-doesnt-work).

This is a learning project. Before you put it online, use a real database password and limit login attempts.
