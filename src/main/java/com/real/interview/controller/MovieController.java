package com.real.interview.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.real.interview.model.Movie;
import com.real.interview.service.MovieService;


/**
 * ToDo:
 * 1. Can add custome exception handler.
 * 
 * 
 */
@RestController
@RequestMapping("/movie/")
public class MovieController {
    private static final Logger LOG = LoggerFactory.getLogger(MovieController.class);

    @Autowired
    private MovieService movieService;
    

    @GetMapping("/")
    public List<Movie> getAllMovies(){
        LOG.info("Fetching all the movies");
        return movieService.fetchAll();
    }

    @PostMapping("/createMovie")
    public Movie createMovie(@RequestBody Movie movie){
        //ToDo: Can make Nonnull 
        //ToDo: Need to handle the failure case as well. Hence need to change the return type.
        
        return movieService.saveMovie(movie); 
    }

    @GetMapping("/getByTitleAndYear")
    public Movie fetchMovieByTitleAndYear(@RequestParam String title, @RequestParam Integer releaseYear){
        return movieService.findByTitleAndReleaseYear(title, releaseYear); //Ditto: Change responseType
    }

    //Here we can add other API such as delete/update etc.
}
