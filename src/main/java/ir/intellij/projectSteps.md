```
Cinema Watchlist System (User
Registration and Movie Selection)
In this exercise, you will build a system where users can register and add
movies to their watchlist. Ticket purchase is not included yet.
📦 Entities & Relationship

Each user can select multiple movies for their watchlist.
⭕️ Step 1: Create Models

1. User
id → User ID (Primary Key)
username → Username
email → Email
password → Password

2. Movie
id → Movie ID (Primary Key)
title → Movie title
genre → Genre
duration → Duration

⭕️ Step 2: User Registration
1. Create a Servlet named UserServlet with URL mapping /users.
2. Receive user data (username, email, password) from a form.
3. Save the user in the database using Hibernate.
4. Response: User registered successfully

⭕️ Step 3: Add Movie
1. Create a Servlet named MovieServlet with URL mapping /movies.
2. Receive movie data (title, genre, duration) from a form.
3. Save the movie in the database using Hibernate.
4. Response: Movie added successfully

⭕️ Step 4: User Selects a Movie (Add to Watchlist)
1. Create a Servlet named UserMovieServlet with URL mapping /user-
movies.

2. Receive userId and movieId from a form.
3. Add the movie to the user’s watchlist in the database.
4. Respond: Movie added to your watchlist

⭕️ Step 5: View User Watchlist
5. Implement GET method in UserMovieServlet.
6. Receive userId and fetch the user’s selected movies from the database.
7. Display the response in simple HTML.

⭕️ Optional Challenges
8. Allow users to remove movies from their watchlist.
```

### Steps & details:
- create structure of project ( persist, xml, pom, database)
- reading the requirements
- create a model
- create packages 
- write all services 
- write html files
- create servlet steps
- display shows of bookmark

### details:
- register
- watching watchlist movies

### relational
- user >> [many] >> movies [one to many]

### ReadingRequirement
- why Double
- - exercise of extend and implement and compare of 