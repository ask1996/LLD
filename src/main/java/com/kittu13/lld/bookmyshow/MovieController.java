package com.kittu13.lld.bookmyshow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieController {

    Map<City, List<Movie>> cityMovies;
    List<Movie> movies;
    MovieController(){
        cityMovies = new HashMap<>();
        movies = new ArrayList<>();
    }

    public void AddMovies(Movie movie, City city){
        movies.add(movie);
        List<Movie> ls = cityMovies.getOrDefault(city, new ArrayList<>());
        movies.add(movie);
        cityMovies.put(city, ls);
    }

    Movie getMovieByName(String movieName) {

        for(Movie movie : movies) {
            if((movie.getName()).equals(movieName)) {
                return movie;
            }
        }
        return null;
    }


    List<Movie> getMoviesByCity(City city) {
        return cityMovies.get(city);
    }

}
