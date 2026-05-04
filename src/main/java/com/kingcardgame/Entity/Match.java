package com.kingcardgame.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Getter
@Setter
@Table(name = "MATCH_TABLE")
@AllArgsConstructor
@NoArgsConstructor
@Entity
@NamedQueries({
        @NamedQuery(name = "Match.findAll", query = "SELECT m FROM Match m")
})

public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToMany
    @JoinTable(
            name = "MATCH_PLAYER",
            joinColumns = @JoinColumn(name = "match_id"),
            inverseJoinColumns = @JoinColumn(name = "player_id")
    )
    private List<Player> players;

    @ManyToOne
    @JoinColumn (name = "TOURNAMENT_ID")
    private Tournament tournament;
    //private ;
    // tricks:
    //
    // K C B D 2P K -J | +J A A
    @OneToMany(mappedBy = "match")
    private List<Trick> trick;
}
