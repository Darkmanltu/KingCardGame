package com.kingcardgame.Controller;

import com.kingcardgame.Entity.Registration;
import com.kingcardgame.Persistance.PlayerDAO;
import com.kingcardgame.Entity.Player;
import com.kingcardgame.Persistance.RegistrationDAO;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class PlayerBean implements Serializable {

    @Inject
    private PlayerDAO playerDAO;

    @Inject
    RegistrationDAO registrationDAO;

    @Getter @Setter
    private Player newPlayer = new Player();

    @Getter
    private List<Player> players;

    @PostConstruct
    public void init() {
        players = playerDAO.findAll();
    }

    public String savePlayer() {
        playerDAO.persist(newPlayer);
        return "players?faces-redirect=true";
    }

    public String deletePlayer(Integer id) {
        playerDAO.delete(id);
        return "players?faces-redirect=true";
    }

    public List<Registration> getRegistrations (Player p) {
        return registrationDAO.findAllRegistrationsByPlayer(p);
    }
}