package dev.farhan.movieist;

import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import dev.farhan.movieist.movies.MovieRepository;
import dev.farhan.movieist.movies.ReviewRepository;
import org.springframework.data.mongodb.core.MongoTemplate;

@TestConfiguration
public class TestMongoConfig {
    @Bean
    public MovieRepository movieRepository() {
        return Mockito.mock(MovieRepository.class);
    }

    @Bean
    public MongoTemplate mongoTemplate() {
        return Mockito.mock(MongoTemplate.class);
    }

    @Bean
    public ReviewRepository reviewRepository() {
        return Mockito.mock(ReviewRepository.class);
    }
}
