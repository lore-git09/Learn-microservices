package com.lori.learning.movie_catalog_service.controller;

import com.lori.learning.movie_catalog_service.model.MovieInfo;
import com.lori.learning.movie_catalog_service.model.MovieInfoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MovieInfoController {

    private final MovieInfoRepository movieInfoRepository;

    public MovieInfoController(MovieInfoRepository movieInfoRepository){
        this.movieInfoRepository =movieInfoRepository;
    }

    @PostMapping("/movie-info/save")
    List<MovieInfo> saveAll(@RequestBody List<MovieInfo> moviesInfoslist ){

        return movieInfoRepository.saveAll(moviesInfoslist);
    }

    @GetMapping("/movie-info/list")
    List<MovieInfo> getAll(){
        return movieInfoRepository.findAll();
    }

    @GetMapping("/movie-info-find-by-path-id/{movieInfoId}")
    public String findByPathId(@PathVariable Long movieInfoId){
       var movieInfoOptional= movieInfoRepository.findById(movieInfoId);
       return movieInfoOptional.map(MovieInfo::getPath).orElseThrow();
    }



}
