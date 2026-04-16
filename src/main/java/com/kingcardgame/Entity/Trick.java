package com.kingcardgame.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

import java.util.List;

@Table (name = "Trick_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Trick {


        @Id
        @GeneratedValue
        private int id;

        @ManyToOne
        @JoinColumn (name = "match_id")
        private Match match;

        @ManyToOne
        @JoinColumn(name = "player_id")
        private Player gameAuthor;

        // Vieno zadimo taskai kiekvienam zaidejui (4 zaidejai)
        // is viso +240 || +120 || -40 || -240
        @OneToOne (mappedBy = "points_id")
        private PlayerPoints player_points;





}
