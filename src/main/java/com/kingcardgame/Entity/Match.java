package com.kingcardgame.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Match {

    @Id
    @GeneratedValue
    private Integer id;

    //private ;
    // tricks:
    // K C B D 2P K -J | +J A A
    @OneToMany(mappedBy = "match")
    private List<Trick> trick;
}
