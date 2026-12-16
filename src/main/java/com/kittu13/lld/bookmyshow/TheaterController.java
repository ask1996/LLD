package com.kittu13.lld.bookmyshow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TheaterController {

    Map<City, List<Theater>> cityTheater;
    List<Theater> theaters;

    void addTheatre(Theater theatre, City city) {

        theaters.add(theatre);

        List<Theater> theatres = cityTheater.getOrDefault(city, new ArrayList<>());
        theatres.add(theatre);
        cityTheater.put(city, theatres);
    }

    Map<Theater, List<Show>> getAllShow(Movie movie, City city) {
        Map<Theater, List<Show>> allShows = new HashMap<>();
        List<Theater> thrs = cityTheater.get(city);
        for(Theater t: thrs){
            List<Show> shows = new ArrayList<>();
            List<Show> inthr = t.getShows();
            for(Show s: inthr){
                if(s.getMovie().getName().equals(movie.getName())){
                    shows.add(s);
                }
            }
            if(!shows.isEmpty()) {
                allShows.put(t, shows);
            }
        }
       return allShows;
    }

}
