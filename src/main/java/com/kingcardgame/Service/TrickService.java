package com.kingcardgame.Service;

import com.kingcardgame.Entity.Trick;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class TrickService {

    @PersistenceContext(unitName = "kingcardgamePU")
    private EntityManager em;

    public void create(Trick trick) {
        em.persist(trick);
    }

    public Trick findById(Integer id) {
        return em.find(Trick.class, id);
    }

    public List<Trick> findAll() {
        return em.createQuery("SELECT t FROM Trick t", Trick.class).getResultList();
    }

    public Trick update(Trick trick) {
        return em.merge(trick);
    }

    public void delete(Integer id) {
        Trick trick = findById(id);
        if (trick != null) {
            em.remove(trick);
        }
    }
}