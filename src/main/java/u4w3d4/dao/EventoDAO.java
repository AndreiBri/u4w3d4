package u4w3d4.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import u4w3d4.entities.Concerto;
import u4w3d4.entities.Evento;
import u4w3d4.entities.PartitaDiCalcio;
import u4w3d4.enums.Genere;

import java.util.List;
import java.util.UUID;

public class EventoDAO {

    private final EntityManager em;

    public EventoDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Evento evento) {
        EntityTransaction transaction = this.em.getTransaction();

        try {
            transaction.begin();
            em.persist(evento);
            transaction.commit();
            System.out.println("Evento salvato");
        } catch (Exception e) {
            transaction.rollback();
            System.out.println("Errore nel salvataggio");
            e.printStackTrace();
        }
    }

    //  GET BY ID (UUID)
    public Evento getById(UUID id) {
        return em.find(Evento.class, id);
    }

    //  DELETE (UUID)
    public void delete(UUID id) {
        Evento found = this.getById(id);

        if (found == null) {
            System.out.println("Evento non trovato");
            return;
        }

        EntityTransaction transaction = this.em.getTransaction();

        try {
            transaction.begin();
            em.remove(found);
            transaction.commit();
            System.out.println("Elemento eliminato con successo");
        } catch (Exception ex) {
            transaction.rollback();
            System.out.println("Errore eliminazione");
        }
    }

    // Concerti in streaming
    public List<Concerto> getConcertiInStreaming(boolean streaming) {
        TypedQuery<Concerto> query = em.createQuery(
                "SELECT c FROM Concerto c WHERE c.inStreaming = :streaming",
                Concerto.class
        );
        query.setParameter("streaming", streaming);
        return query.getResultList();
    }

    // Concerti per genere
    public List<Concerto> getConcertiPerGenere(Genere genere) {
        TypedQuery<Concerto> query = em.createQuery(
                "SELECT c FROM Concerto c WHERE c.genere = :genere",
                Concerto.class
        );
        query.setParameter("genere", genere);
        return query.getResultList();
    }

    // Partite vinte in Casa
    public List<PartitaDiCalcio> getPartiteVinteInCasa() {
        String jpql = "SELECT p FROM PartitaDiCalcio p WHERE p.numeroGolSquadraDiCasa > p.numeroGolSquadraOspite";
        TypedQuery<PartitaDiCalcio> query = em.createQuery(jpql, PartitaDiCalcio.class);
        return query.getResultList();
    }

    //Partite vinte in Trasferta
    public List<PartitaDiCalcio> getPartiteVinteTrasferta() {
        String jpql = "SELECT p FROM PartitaDiCalcio p WHERE p.numeroGolSquadraOspite > p.numeroGolSquadraDiCasa";
        TypedQuery<PartitaDiCalcio> query = em.createQuery(jpql, PartitaDiCalcio.class);
        return query.getResultList();
    }
}