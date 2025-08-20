package com.lori.learning.movie_streaming_service.controller;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MovieCatalogService {

    //this variable help me to access one istance of the streamingservice
    public static final String CATALG_SERVICE = "http://movie-catalog-service";

    private  final RestTemplate restTemplate;

    public MovieCatalogService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }

    public  String getMoviePath(Long movieInfoId){
      var response = restTemplate.getForEntity(CATALG_SERVICE + "/movie-info-find-by-path-id/{movieInfoId}", String.class, movieInfoId);
        return response.getBody();
    }
}
