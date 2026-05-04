package com.kingcardgame.Controller;

import com.kingcardgame.Persistance.MatchDAO;
import com.kingcardgame.Persistance.PlayerDAO;
import com.kingcardgame.Entity.Match;
import com.kingcardgame.Entity.Player;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Named
@RequestScoped
public class PlayerInfoBean implements Serializable {

    @Inject
    private PlayerDAO playerDAO;

    @Inject
    private MatchDAO matchDAO;

    @Getter
    private Player player;

    @Getter
    private List<Match> matches;

    @PostConstruct
    public void init() {
        Map<String, String> params = FacesContext.getCurrentInstance()
                .getExternalContext().getRequestParameterMap();
        String idParam = params.get("playerId");
        if (idParam != null) {
            Integer playerId = Integer.parseInt(idParam);
            player = playerDAO.findOne(playerId);
         //   matches = matchDAO.findByPlayer(playerId);
        }
    }
}