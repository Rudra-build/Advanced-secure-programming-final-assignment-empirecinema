package uk.ac.richmond.empirecinema.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private Boolean isRunning;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    public Movie() {
    }

    public Movie(Long id, String title, Boolean isRunning, Screen screen) {
        this.id = id;
        this.title = title;
        this.isRunning = isRunning;
        this.screen = screen;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Boolean getIsRunning() {
        return isRunning;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIsRunning(Boolean isRunning) {
        this.isRunning = isRunning;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
}