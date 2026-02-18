package dev.farhan.movieist;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OmdbService {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String apiKey = "56f9febf";
    private final String baseUrl = "http://www.omdbapi.com/";

    public String getMovieByImdbId(String imdbId) {
        String url = baseUrl + "?i=" + imdbId + "&apikey=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }
}