package com.kingcardgame.Persistance;

import com.kingcardgame.Entity.Match;
import com.kingcardgame.Entity.Player;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class MatchDAO {

    @Inject
    private EntityManager em;

    @Transactional
    public void persist(Match match) {
        em.persist(match);
    }

    public Match findOne(Integer id) {
        return em.find(Match.class, id);
    }

    public List<Match> findAll() {
        return em.createNamedQuery("Match.findAll", Match.class).getResultList();
    }

//    public List<Match> findByPlayer(Integer playerId) {
//        return em.createQuery(
//                        "SELECT m FROM Match m JOIN m.players p " +
//                                "WHERE p.id = :pid", Match.class)
//                .setParameter("pid", playerId)
//                .getResultList();
//    }

    public List<Match> findByTournament(Integer tournamentId) {
        return em.createQuery(
                        "SELECT m FROM Match m WHERE m.tournament.id = :tid", Match.class)
                .setParameter("tid", tournamentId)
                .getResultList();
    }

    @Transactional
    public Match update(Match match) {
        return em.merge(match);
    }

    @Transactional
    public void delete(Integer id) {
        Match m = findOne(id);
        if (m != null) em.remove(m);
    }
}