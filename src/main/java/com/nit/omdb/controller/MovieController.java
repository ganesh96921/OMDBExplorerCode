package com.nit.omdb.controller;


import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.nit.omdb.service.OmdbService;

/**
 * REST Controller.
 * Endpoints:
 * GET /api/search?q={title}
 * GET /api/movie/{id}
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow React to call if running separate port (optional)
public class MovieController {

    @Autowired
    private OmdbService omdbService;

    // Endpoint to search: localhost:8080/api/search?q=batman
    @GetMapping("/search")
    public Map search(@RequestParam("q") String query) {
        return omdbService.searchMovies(query);
    }

    // Endpoint for details: localhost:8080/api/movie/tt0372784
    @GetMapping("/movie/{id}")
    public Map getDetails(@PathVariable("id") String id) {
        return omdbService.getMovieDetails(id);
    }
}
