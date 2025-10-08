package com.real.interview.controller;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;

import com.real.interview.model.Movie;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class MovieControllerTest {

    @LocalServerPort
	private int port;

	@Autowired
	private TestRestTemplate restTemplate;

    @Test
    void testCreateMovie() {
        String baseUrl = "http://localhost:" + port + "/movie/createMovie";
        Movie movie = new Movie("ABC", 2020);
        HttpEntity<Movie> request = new HttpEntity<>(movie);
        ResponseEntity<Movie> response = restTemplate.postForEntity(baseUrl, request, Movie.class);
       
        assertEquals(response.getStatusCode(), 200); //Ideally we should check for 201
        assertNotNull(response.getBody());
        assertEquals(response.getBody().getReleaseYear(), 2020);

    }

    @Test
    void testFetchMovieByTitleAndYear() {

    }

    @Test
    void testGetAllMovies() {

    }
}
