package com.kingcardgame.Entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Table(name = "PLAYER_POINTS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class PlayerPoints {

    @Id
    @GeneratedValue
    private Integer id;

    @Column
    private Integer points_1;

    @Column
    private Integer points_2;

    @Column
    private Integer points_3;

    @Column
    private Integer points_4;

    @ManyToOne
    @JoinColumn(name = "points_id")
    private Trick trick;


}
