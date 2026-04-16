package com.kingcardgame.Service;

import com.kingcardgame.Entity.Match;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class MatchService {

    @PersistenceContext(unitName = "kingcardgamePU")
    private EntityManager em;

    public void create(Match match) {
        em.persist(match);
    }

    public Match findById(Integer id) {
        return em.find(Match.class, id);
    }

    public List<Match> findAll() {
        return em.createQuery("SELECT m FROM Match m", Match.class).getResultList();
    }

    public Match update(Match match) {
        return em.merge(match);
    }

    public void delete(Integer id) {
        Match match = findById(id);
        if (match != null) {
            em.remove(match);
        }
    }
}