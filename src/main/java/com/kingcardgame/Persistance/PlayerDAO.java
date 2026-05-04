package com.kingcardgame.Persistance;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import com.kingcardgame.Entity.Player;
import com.kingcardgame.Entity.Registration;

@ApplicationScoped
public class PlayerDAO {

    @Inject
    private EntityManager em;

    @Transactional
    public void persist(Player player){
        this.em.persist(player);
    }

    public Player findOne(Integer id){
        return em.find(Player.class, id);
    }

    public List<Player> findAll(){
        return em.createNamedQuery("Player.findAll", Player.class).getResultList();
    }

    @Transactional
    public void delete(Integer id) {
        Player p = findOne(id);
        if (p != null) em.remove(p);
    }
    @Transactional
    public Player update(Player player){
        return this.em.merge(player);
    }

}
