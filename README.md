# Sileo.2

Sileo.2 is a personal digital space for readers and aspiring writers. It combines a digital library and a literary archive, allowing users to keep track of their reading and create their own literary works.

## Technologies

- Java 11
- Maven
- PostgreSQL
- JDBC
- BCrypt for password hashing
- Docker for local database setup

## Features

- **User accounts** – registration and login with password hashing.
- **Books and authors** – adding and retrieving books and authors, including their relationships.
- **Personal library** – adding books to a personal reading list and managing reading status, ratings, reviews and dates.
- **Literary works** – creating, viewing and editing personal works.
- **Publishing** – setting literary works as private or public.
- **Comments** – adding and viewing comments on public works.

## Database

The PostgreSQL database consists of seven tables:

- `users` – user accounts
- `book` – books
- `author` – authors
- `book_author` – relationships between books and authors
- `reading_entry` – users' personal reading records
- `literary_work` – user-created literary works
- `comment` – comments on literary works

The database schema is located in `src/main/resources/schema.sql`.

## Project Structure

```text
src/
  main/
    java/bg/sileo/
      dao/          # Database access classes
      model/        # Data models
      service/      # Business logic
      DatabaseConnection.java
      Main.java
    resources/
      schema.sql
      static/
        css/
        js/
```

## Running the Project

1. Create a PostgreSQL database named `sileo2`.
2. Execute `src/main/resources/schema.sql` to create the tables.
3. Create the database user `sileo_app` and grant it the necessary permissions.
4. Set the database password as an environment variable:

```bash
export SILEO_DB_PASSWORD='your_password'
```

5. Compile the project:

```bash
mvn compile
```

6. Run the application:

```bash
mvn exec:java -Dexec.mainClass="bg.sileo.Main"
```

The application uses JDBC to connect to the PostgreSQL database.

## Current Status

The Java backend and database operations have been implemented and tested through individual tests. The current `Main` class checks the database connection.

The `static/css` and `static/js` directories are prepared for a future user interface, which has not yet been implemented.