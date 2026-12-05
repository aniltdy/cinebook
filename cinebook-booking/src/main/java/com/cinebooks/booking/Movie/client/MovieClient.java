package com.cinebooks.booking.Movie.client;

import com.cinebooks.booking.Movie.Dto.MovieResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
@Getter
public class MovieClient {
    private final RestClient restClient;

    public MovieClient(@Qualifier("loadBalancedRestClientBuilder")
                       RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    public MovieResponse getMovieById(Long movieId) {
        try {
            return restClient
                    .get()
                    .uri("http://cinebooks/api/movies/{id}", movieId)
                    .retrieve()
                    .body(MovieResponse.class);
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found with id:" + movieId);
        }
    }
}