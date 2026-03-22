package sma.videotheque.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name,bio;

    @ManyToMany(mappedBy = "actors")//Film is the Master of the MTM
    private List<Film> films;

}
