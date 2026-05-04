package com.kingcardgame.Controller;

import com.kingcardgame.Entity.Registration;
import com.kingcardgame.Persistance.TournamentDAO;
import com.kingcardgame.Persistance.PlayerDAO;
import com.kingcardgame.Persistance.RegistrationDAO;
import com.kingcardgame.Entity.RegistrationStatus;
import com.kingcardgame.Entity.Tournament;
import com.kingcardgame.Entity.Player;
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
public class TournamentBean implements Serializable {

    @Inject
    private TournamentDAO tournamentDAO;

    @Inject
    private PlayerDAO playerDAO;

    @Inject
    private RegistrationDAO registrationDAO;

    @Getter @Setter
    private Tournament newTournament = new Tournament();

    @Getter @Setter
    private Integer selectedPlayerId;

    @Getter @Setter
    private Integer selectedTournamentId;

    @Getter @Setter
    private Integer filterTournamentId;

    @Getter
    private List<Tournament> tournaments;

    @Getter
    private List<Player> allPlayers;

    @PostConstruct
    public void init() {
        tournaments = tournamentDAO.findAll();
        allPlayers = playerDAO.findAll();
    }

    public String saveTournament() {
        tournamentDAO.persist(newTournament);
        return "tournaments?faces-redirect=true";
    }

    public String deleteTournament(Integer id) {
        tournamentDAO.delete(id);
        return "tournaments?faces-redirect=true";
    }

    public String registerPlayer() {
        Tournament tournament = tournamentDAO.findOne(selectedTournamentId);
        Player player = playerDAO.findOne(selectedPlayerId);

        Registration reg = new Registration();
        reg.setTournament(tournament);
        reg.setPlayer(player);
        reg.setStatus(RegistrationStatus.Registrated);

        registrationDAO.persist(reg);
        return "tournaments?faces-redirect=true";
    }

    public List<Registration> getRegistrationsForTournament(Integer tournamentId) {
        return registrationDAO.findByTournament(tournamentId);
    }
}