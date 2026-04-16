package com.kingcardgame.Service;

import com.kingcardgame.Entity.Player;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class PlayerService {

    @PersistenceContext(unitName = "kingcardgamePU")
    private EntityManager em;

    public void create(Player player) {
        em.persist(player);
    }

    public Player findById(Integer id) {
        return em.find(Player.class, id);
    }

    public List<Player> findAll() {
        return em.createNamedQuery("Player.findAll", Player.class).getResultList();
    }

    public Player update(Player player) {
        return em.merge(player);
    }

    public void delete(Integer id) {
        Player player = findById(id);
        if (player != null) {
            em.remove(player);
        }
    }
}