package dev.farhan.movieist;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class HomeController {

    @Autowired
    private OmdbService omdbService;

    @GetMapping("/")
    public String home() {
        return "Movieist API is running!";
    }

    @GetMapping("/omdb")
    public String getMovie(@RequestParam String imdbId) {
        return omdbService.getMovieByImdbId(imdbId);
    }
}

// Started MovieistApplication in X.XXX seconds (JVM running for X)

// Application properties

// Example request: http://localhost:8080/omdb?imdbId=tt3896198
