package com.kingcardgame.Entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Getter
@Setter
@Table (name = "Registration")
@NamedQueries(
        {
                @NamedQuery(name = "Registration.findAll",
                        query = "SELECT r FROM Registration r"),
                @NamedQuery(name = "Registration.findByTournament",
                        query = "SELECT r FROM Registration r WHERE r.tournament.id = :tournamentId"),
                @NamedQuery(name = "Registration.findAllByPlayer",
                        query = "SELECT r FROM Registration r WHERE r.player.id = :playerId")
        }
)
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "tournament_id")
    private Tournament tournament;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @Column (name = "STATUS")
    private RegistrationStatus status;
}
