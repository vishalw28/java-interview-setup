package com.real.interview.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.real.interview.model.Movie;

@Repository
public interface  MovieRepository extends JpaRepository<Movie, Long>{

    Movie findByTitleAndReleaseYear(String title, Integer releaseYear);
    
}
