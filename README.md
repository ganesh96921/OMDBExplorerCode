# OMDB Movie Explorer 🎬

OMDB Movie Explorer is a simple full-stack application that lets you search movies using the public [OMDB API](https://www.omdbapi.com/).  
It has:

- A **Java Spring Boot** backend (web service API with caching)
- A **React** frontend (search dashboard UI)

Everything runs **locally on your machine**.

---

## ✨ Features

### Backend (Java + Spring Boot)
- RESTful API endpoints under `/api/movies`
- Calls the public OMDB API
- In-memory cache:
  - Caches movie search and detail responses
  - Cache expiry + max size
- API key stored securely in `application.properties`
- CORS enabled for local React frontend
- Runs on **http://localhost:8080**

### Frontend (React)
- Search movies/series by title
- Results grid with poster, title, and year
- Click movie card to view full details:
  - Plot, Director, Actors, Ratings, Genre, IMDB Rating
- Mark movies as **favorites** (stored in memory on client side)
- Responsive layout:
  - Works on **desktop and mobile**
- Error handling:
  - Shows proper messages for network errors / no results

Runs on **http://localhost:3000**

---

## 🧱 Tech Stack

**Backend**
- Java
- Spring Boot (Web)
- REST APIs
- In-memory cache (custom)

**Frontend**
- React (Create React App)
- JavaScript (ES6+)
- HTML + CSS (responsive layout)
- Fetch API for HTTP requests

---

🔐 Configuration (API Key)
You need an OMDB API key. Get it from:
👉 https://www.omdbapi.com/apikey.aspx

Add it to your backend application.properties:

properties
Copy code
server.port=8080
omdb.api.key=YOUR_OMDB_API_KEY_HERE
API_KEY=55a85dfb
Do not hard-code the API key in Java or React code.
Always use @Value("${omdb.api.key}") in the service.

🚀 Running the Project
1️⃣ Backend – Spring Boot (Java)
Open the project in Eclipse (or any IDE).

Make sure dependencies are resolved (Maven → Update Project).

Run the main class:

text
Copy code
OmdbMovieExplorerApplication.java
Backend runs at:

text
Copy code
http://localhost:8080
Test API endpoints in browser/Postman:

text
Copy code
# Search movies
http://localhost:8080/api/movies/search?title=Batman&page=1

# Get movie details
http://localhost:8080/api/movies/tt0372784
If you open just http://localhost:8080/, the HomeController returns a simple status message.

2️⃣ Frontend – React App
Go to frontend folder in terminal:

bash
Copy code
cd omdb-movie-explorer-frontend
Install dependencies (first time):

bash
Copy code
npm install
Start the development server:

bash
Copy code
npm start
Open in browser:

text
Copy code
http://localhost:3000
The React app will call the backend at http://localhost:8080/api/movies/....

🌐 REST Endpoints (Backend)
1. Search Movies
URL

http
Copy code
GET /api/movies/search?title={title}&page={page}
Example

http
Copy code
GET http://localhost:8080/api/movies/search?title=Batman&page=1
Response (SearchResponseDto → based on OMDB Search result)

json
Copy code
{
  "Search": [
    {
      "Title": "Batman Begins",
      "Year": "2005",
      "imdbID": "tt0372784",
      "Type": "movie",
      "Poster": "..."
    }
  ],
  "totalResults": "123",
  "Response": "True"
}
2. Movie Detail
URL

http
Copy code
GET /api/movies/{imdbId}
Example

http
Copy code
GET http://localhost:8080/api/movies/tt0372784
Response (MovieDetailDto → mapped from OMDB detail response)

Contains fields like Title, Year, Genre, Director, Actors, Plot, Ratings, imdbRating, etc.

🧠 Caching Behavior
The backend uses a simple in-memory cache:

A SimpleCache class stores responses with:

Key: e.g. search:Batman:1 or detail:tt0372784

Value: JSON or DTO data

Cache expiry (e.g. 5 minutes)

Max size (e.g. 50 entries) → older entries removed when full

This reduces external calls to the OMDB API and speeds up the UI.

📱 Responsive UI
Layout uses flexbox + grid for:

Left panel: Search + Results

Right panel: Movie Details + Favorites

CSS media queries adjust layout for:

Desktop (two columns)

Mobile (stacked vertically)

Movie cards adapt to width using grid-template-columns: repeat(auto-fill, minmax(...))

🛠 Error Handling
Frontend handles errors like:

Empty search query

No movies found

Network/server failure

Invalid OMDB response

It shows user-friendly messages in an error box instead of crashing the UI.

✅ How to Use
Start backend (localhost:8080)

Start frontend (localhost:3000)

Open the browser at http://localhost:3000

Type a movie/series name (e.g., Inception, Batman) in the search bar

Click on:

A movie card or Details → shows full detail on right

Favorite button → adds to Favorites list

🔮 Possible Improvements (Future Work)
Use Redis instead of in-memory cache

Add pagination UI using totalResults

Persist favorites in localStorage or database

Add filters (Year, Type, Rating)

Add tests (JUnit for backend, Jest/React Testing Library for frontend)
