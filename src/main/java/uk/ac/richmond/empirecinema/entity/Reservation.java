package uk.ac.richmond.empirecinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    private Boolean isReserved;

    public Reservation() {
    }

    public Reservation(Long id, Seat seat, Movie movie, Boolean isReserved) {
        this.id = id;
        this.seat = seat;
        this.movie = movie;
        this.isReserved = isReserved;
    }

    public Long getId() {
        return id;
    }

    public Seat getSeat() {
        return seat;
    }

    public Movie getMovie() {
        return movie;
    }

    public Boolean getIsReserved() {
        return isReserved;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public void setIsReserved(Boolean isReserved) {
        this.isReserved = isReserved;
    }
}