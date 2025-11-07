# Movie Library Web App 🎬

## Overview
This web application allows users to browse movies, search by title or genre, rate movies (1–5), and write comments. Administrators can also add, edit, and delete movies.

## Technologies
- Java (Servlets + JSP)
- JPA/Hibernate for entity mapping
- Bootstrap for UI
- Maven for build management
- Relational database (e.g., MySQL, PostgreSQL)
- Apache Tomcat (or another Servlet container)

## Project Structure
- `model/` — contains entity classes such as `Movie`, `User`, `Comment`, `Rating`
- `repository/` — data access layer (CRUD operations)
- `service/` — business logic (e.g., average rating calculation, search)
- `servlet/` — HTTP servlets handling requests (movie list, details, add comment, etc.)
- `views/` — JSP files for rendering pages
- `css/` — custom stylesheets for pages

## Features

### For Admin
- View the list of movies
- Search movies by title or genre
- View movie details: genre, duration, release date, average rating, comments
- Submit a rating (1–5) and a comment for a movie
- View all movies with administrative controls
- Add a new movie (title, genre, duration, release date, poster image)
- update exiting profile

## Implementation Notes
- The `Movie` entity contains a `rating` field for initial or default rating, but the actual average rating of all user submissions is computed via `RatingService`.
- In the movie list servlet (`MovieLibraryServlet`), a `Map<Long, Double>` (`avgRatings`) is built: for each movie ID → average rating value. This map is passed to the JSP to display the dynamic average.
- JSP pages use JSTL/EL and minimize raw scriptlets for readability and easier maintenance.
- Defensive checks included: verifying non-null parameters, redirecting when required, preventing `NullPointerException` or `NumberFormatException`.
- Servlet URL patterns such as `/admin/allMovies`, `/admin/movieDetails`, `/admin/addComment` are organized by role and function.  
