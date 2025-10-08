package com.real.interview.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.real.interview.model.Movie;
import com.real.interview.repository.MovieRepository;

@Service
public class MovieService {
    
    @Autowired
    private MovieRepository movieRepository;

    public Movie findByTitleAndReleaseYear(String title, Integer releaseYear){
        return movieRepository.findByTitleAndReleaseYear(title, releaseYear);
    }

    public Movie saveMovie(Movie movie){
        return movieRepository.save(movie);
    }

    public List<Movie> fetchAll(){
        return movieRepository.findAll();
    }
}
