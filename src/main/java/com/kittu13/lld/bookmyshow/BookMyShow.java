package com.kittu13.lld.bookmyshow;

import java.util.ArrayList;
import java.util.List;

public class BookMyShow {
    MovieController movieController;
    TheaterController theatreController;

    BookMyShow() {
        movieController = new MovieController();
        theatreController = new TheaterController();
    }



    public static void main(String[] args) {
        BookMyShow bms = new BookMyShow();

    }

    private List<Seat> createSeats(){
        List<Seat> seats = new ArrayList<>();

        //1 to 40 : SILVER
        for (int i = 0; i < 40; i++) {
            Seat seat = new Seat();
            seat.setId(i);
            seat.setType("SILVER");
            seats.add(seat);
        }

        //41 to 70 : SILVER
        for (int i = 40; i < 70; i++) {
            Seat seat = new Seat();
            seat.setId(i);
            seat.setType("GOLD");
            seats.add(seat);
        }

        //1 to 40 : SILVER
        for (int i = 70; i < 100; i++) {
            Seat seat = new Seat();
            seat.setId(i);
            seat.setType("PLATINUM");
            seats.add(seat);
        }

        return seats;

    }

    private void createMovies() {

        //create Movies1
        Movie avengers = new Movie();
        avengers.setId(1);
        avengers.setName("AVENGERS");
        avengers.setDuration(128);

        //create Movies2
        Movie baahubali = new Movie();
        avengers.setId(2);
        avengers.setName("BAHUBALI");
        avengers.setDuration(128);


        //add movies against the cities
        movieController.AddMovies(avengers, City.Hyd);
        movieController.AddMovies(avengers, City.Bng);
        movieController.AddMovies(baahubali, City.Hyd);
        movieController.AddMovies(baahubali, City.Bng);
    }


}
