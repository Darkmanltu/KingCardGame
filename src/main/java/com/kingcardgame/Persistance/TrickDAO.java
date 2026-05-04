package com.kingcardgame.Persistance;

import com.kingcardgame.Entity.Trick;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TrickDAO {

    @Inject
    private EntityManager em;

    @Transactional
    public void persist(Trick trick) {
        em.persist(trick);
    }

    public Trick findOne(Integer id) {
        return em.find(Trick.class, id);
    }

    public List<Trick> findAll() {
        return em.createQuery("SELECT t FROM Trick t", Trick.class)
                .getResultList();
    }

    public List<Trick> findByMatch(Integer matchId) {
        return em.createQuery(
                        "SELECT t FROM Trick t WHERE t.match.id = :mid", Trick.class)
                .setParameter("mid", matchId)
                .getResultList();
    }

    @Transactional
    public Trick update(Trick trick) {
        return em.merge(trick);
    }

    @Transactional
    public void delete(Integer id) {
        Trick t = findOne(id);
        if (t != null) em.remove(t);
    }
}