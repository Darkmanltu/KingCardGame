package com.kingcardgame.Persistance;

import com.kingcardgame.Entity.Player;
import com.kingcardgame.Entity.Registration;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class RegistrationDAO {

    @Inject
    private EntityManager em;

    @Transactional
    public void persist(Registration registration) {
        em.persist(registration);
    }

    public Registration findOne(Integer id) {
        return em.find(Registration.class, id);
    }

    public List<Registration> findAll() {
        return em.createNamedQuery("Registration.findAll", Registration.class).getResultList();
    }

    public List<Registration> findByTournament(Integer tournamentId) {
        return em.createNamedQuery("Registration.findByTournament", Registration.class)
                .setParameter("tournamentId", tournamentId)
                .getResultList();
    }

    @Transactional
    public void delete(Integer id) {
        Registration r = findOne(id);
        if (r != null) em.remove(r);
    }
    public List<Registration> findAllRegistrationsByPlayer(Player player){
        return em.createNamedQuery("Registration.findAllByPlayer", Registration.class)
                .setParameter("playerId", player.getId()).getResultList();
    }
}