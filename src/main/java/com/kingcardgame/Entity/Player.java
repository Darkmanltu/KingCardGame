package com.kingcardgame.Entity;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;


@Setter
@Getter
@Table (name = "PLAYER")
@AllArgsConstructor
@NoArgsConstructor

@NamedQueries(
        {
            @NamedQuery(name = "Player.findAll",
                    query =  "SELECT p FROM Player as p")
        }
)
@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name =  "NAME")
    private String name;

    @Column(name =  "SURNAME")
    private String surname;

    @Column(name = "elo")
    private Integer elo;

    @ManyToMany(mappedBy = "players")
    private List<Match> matches;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL)
    private List<Registration> registrations = new ArrayList<>();



}
