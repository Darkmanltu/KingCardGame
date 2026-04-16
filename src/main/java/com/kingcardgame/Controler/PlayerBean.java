package com.kingcardgame.Controller;

import com.kingcardgame.Entity.Player;
import com.kingcardgame.Service.PlayerService;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;
import java.util.List;

@ManagedBean(name = "playerBean")
@ViewScoped
public class PlayerBean implements Serializable {

    @EJB
    private PlayerService playerService;

    @Getter @Setter
    private Player selectedPlayer = new Player();

    @Getter
    private List<Player> players;

    @Getter @Setter
    private boolean editMode = false;

    @PostConstruct
    public void init() {
        loadPlayers();
    }

    public void loadPlayers() {
        players = playerService.findAll();
    }

    public String save() {
        if (editMode) {
            playerService.update(selectedPlayer);
        } else {
            playerService.create(selectedPlayer);
        }
        selectedPlayer = new Player();
        editMode = false;
        loadPlayers();
        return null; // stay on same page
    }

    public void prepareEdit(Player player) {
        this.selectedPlayer = player;
        this.editMode = true;
    }

    public void delete(Player player) {
        playerService.delete(player.getId());
        loadPlayers();
    }

    public void prepareNew() {
        this.selectedPlayer = new Player();
        this.editMode = false;
    }
}