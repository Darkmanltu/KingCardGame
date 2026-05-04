package com.kingcardgame.Persistance;

import com.kingcardgame.Entity.Tournament;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TournamentDAO {

    @Inject
    private EntityManager em;

    @Transactional
    public void persist(Tournament tournament) {
        em.persist(tournament);
    }

    public Tournament findOne(Integer id) {
        return em.find(Tournament.class, id);
    }

    public List<Tournament> findAll() {
        return em.createNamedQuery("Tournament.findAll", Tournament.class).getResultList();
    }

    @Transactional
    public Tournament update(Tournament tournament) {
        return em.merge(tournament);
    }

    @Transactional
    public void delete(Integer id) {
        Tournament t = findOne(id);
        if (t != null) em.remove(t);
    }
}