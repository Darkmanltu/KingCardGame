package com.kingcardgame.Controller;

import com.kingcardgame.Persistance.MatchDAO;
import com.kingcardgame.Persistance.TournamentDAO;
import com.kingcardgame.Persistance.PlayerDAO;
import com.kingcardgame.Entity.Match;
import com.kingcardgame.Entity.Tournament;
import com.kingcardgame.Entity.Player;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
@Named
@RequestScoped
public class MatchBean implements Serializable {

    @Inject
    private MatchDAO matchDAO;

    @Inject
    private TournamentDAO tournamentDAO;

    @Inject
    private PlayerDAO playerDAO;

    @Getter @Setter
    private Match newMatch = new Match();

    @Getter @Setter
    private Integer selectedTournamentId;

    @Getter @Setter
    private Integer filterTournamentId;       // ← for filtering

    @Getter @Setter
    private List<Integer> selectedPlayerIds = new ArrayList<>();

    @Getter
    private List<Match> matches;

    @Getter
    private List<Tournament> allTournaments;

    @Getter
    private List<Player> allPlayers;

    @PostConstruct
    public void init() {
        allTournaments = tournamentDAO.findAll();
        allPlayers = playerDAO.findAll();
        // for filtering through url param
        Map<String, String> params = FacesContext.getCurrentInstance()
                .getExternalContext().getRequestParameterMap();
        String tidParam = params.get("tournamentId");
        if (tidParam != null) {
            filterTournamentId = Integer.parseInt(tidParam);
            matches = matchDAO.findByTournament(filterTournamentId);
        } else {
            matches = matchDAO.findAll();
        }
    }

    public String saveMatch() {
        Tournament tournament = tournamentDAO.findOne(selectedTournamentId);
        newMatch.setTournament(tournament);

        List<Player> players = new ArrayList<>();
        for (Integer pid : selectedPlayerIds) {
            players.add(playerDAO.findOne(pid));
        }
        newMatch.setPlayers(players);

        matchDAO.persist(newMatch);
        return "matches?faces-redirect=true";
    }

    public String deleteMatch(Integer id) {
        matchDAO.delete(id);
        return "matches?faces-redirect=true";
    }
}