package sma.videotheque.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import jakarta.validation.constraints.*;


import java.util.Date;
import java.util.List;

@Entity

public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be Blank")
    @Column(name = "titre")
    private String title;

    private String description;
    @Column(name="release_year") //year is an SQL keyword
    private int year;
    private int duration;

    @PastOrPresent(message = "release date must be past")
    private Date releaseDate;

    @ManyToOne
    @NotNull
    private Category category;

    public List<Actor> getActors() {
        return actors;
    }

    public Category getCategory() {
        return category;
    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setActors(List<Actor> actors) {
        this.actors = actors;
    }
    @JsonManagedReference
    @ManyToMany()
    @JoinTable(
            name = "film_actor",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    @NotEmpty
    @Size(min = 1, message = "A film must have at least one artist ")
    private List<@NotNull Actor> actors;

    public String getTitre() {
        return title;
    }

    @JsonManagedReference
    @ManyToMany()
    @JoinTable(
            name = "film_categorie",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id")
    )
    private List<Category> categories ;

    public String getDescription() {
        return description;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public void setCategories(List<Category> categories) {
        this.categories = categories;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public int getDuration() {
        return duration;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }



    public void setDescription(String description) {
        this.description = description;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }
}
