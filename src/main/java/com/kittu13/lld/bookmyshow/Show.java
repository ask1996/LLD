package com.kittu13.lld.bookmyshow;

import java.util.List;

public class Show {
    Screen screen;
    Integer id;

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public List<Integer> getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(List<Integer> seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public int getShowStartTime() {
        return showStartTime;
    }

    public void setShowStartTime(int showStartTime) {
        this.showStartTime = showStartTime;
    }

    Movie movie;
    List<Integer> seatsBooked;
    int showStartTime;
}
