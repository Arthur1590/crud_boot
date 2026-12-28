# CRUD приложение на Spring Boot

# Сгенерировал с помощью ИИ

Простое веб-приложение для работы со списком пользователей.
Можно посмотреть всех пользователей, добавить нового, изменить и удалить.

Проект перенесён со Spring MVC + Hibernate на Spring Boot.

## Технологии

- Java 17
- Spring Boot 3.5 (встроенный Tomcat)
- Spring Web MVC
- Spring Data JPA (Hibernate)
- Thymeleaf
- Bean Validation (Hibernate Validator)
- MySQL
- Maven
- JUnit 5, MockMvc, H2 (для тестов)

## Что изменилось при переносе

| Было (Spring MVC) | Стало (Spring Boot) |
|---|---|
| `WebInit`, `WebConfig`, `HibernateConfig` | автоконфигурация и класс `CrudApplication` |
| `UserDao` и `UserDaoImpl` | `UserRepository` (Spring Data JPA) |
| `db.properties` | `application.properties` |
| `WEB-INF/templates` | `resources/templates` |
| war и отдельный Tomcat | jar со встроенным Tomcat |
| версии каждой библиотеки в `pom.xml` | стартеры и `spring-boot-starter-parent` |

## Как запустить

Нужны JDK 17 или новее, Maven и запущенный MySQL на `localhost:3306`.
База `crud_db` и таблица `users` создадутся сами.

1. Задать логин и пароль от MySQL в переменных окружения.

   Linux / macOS:
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=ваш_пароль
   ```
   Windows (PowerShell):
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="ваш_пароль"
   ```
   В IntelliJ IDEA: Run -> Edit Configurations -> Environment variables.
2. Запустить приложение:
   ```bash
   mvn spring-boot:run
   ```
   Или собрать jar и запустить его:
   ```bash
   mvn clean package
   java -jar target/crud-app.jar
   ```
   Или запустить класс `CrudApplication` из IDE.
3. Открыть http://localhost:8080/users

## Тесты

```bash
mvn test
```

Тесты используют базу H2 в памяти, MySQL для них не нужен.

## Страницы

- `/users` - список пользователей
- `/users/new` - добавление пользователя
- `/users/edit?id=1` - изменение пользователя

