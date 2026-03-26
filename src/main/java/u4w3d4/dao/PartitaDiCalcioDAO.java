package u4w3d4.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import u4w3d4.entities.PartitaDiCalcio;

import java.util.List;

public class PartitaDiCalcioDAO {

    private final EntityManager em;

    public PartitaDiCalcioDAO(EntityManager em) {
        this.em = em;
    }

    // Salvataggio
    public void save(PartitaDiCalcio p) {
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
    }

    // Vittorie in casa
    public List<PartitaDiCalcio> getPartiteVinteInCasa() {
        String jpql = "SELECT p FROM PartitaDiCalcio p WHERE p.numeroGolSquadraDiCasa > p.numeroGolSquadraOspite";
        TypedQuery<PartitaDiCalcio> query = em.createQuery(jpql, PartitaDiCalcio.class);
        return query.getResultList();
    }

    // Vittorie in trasferta
    public List<PartitaDiCalcio> getPartiteVinteTrasferta() {
        String jpql = "SELECT p FROM PartitaDiCalcio p WHERE p.numeroGolSquadraOspite > p.numeroGolSquadraDiCasa";
        TypedQuery<PartitaDiCalcio> query = em.createQuery(jpql, PartitaDiCalcio.class);
        return query.getResultList();
    }

    // Pareggi
    public List<PartitaDiCalcio> getPartitePareggio() {
        String jpql = "SELECT p FROM PartitaDiCalcio p WHERE p.numeroGolSquadraDiCasa = p.numeroGolSquadraOspite";
        TypedQuery<PartitaDiCalcio> query = em.createQuery(jpql, PartitaDiCalcio.class);
        return query.getResultList();
    }
}