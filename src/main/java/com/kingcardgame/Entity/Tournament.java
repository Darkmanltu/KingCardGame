package com.kingcardgame.Entity;

import lombok.*;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TOURNAMENT")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@NamedQueries({
        @NamedQuery(name = "Tournament.findAll", query = "SELECT t FROM Tournament t")
})
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "LOCATION")
    private String location;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL)
    private List<Match> matches;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL)
    private List<Registration> registrations = new ArrayList<>();
}