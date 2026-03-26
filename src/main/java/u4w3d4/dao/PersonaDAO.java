package u4w3d4.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import u4w3d4.entities.Persona;

public class PersonaDAO {

    private final EntityManager em;

    public PersonaDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Persona persona) {
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            em.persist(persona);
            transaction.commit();
            System.out.println("Persona salvata: " + persona);
        } catch (NumberFormatException ex) {
            System.out.println("Persona " + persona + " non salvata");
        }
    }

    public Persona getbyId(long id) {
        return em.find(Persona.class, id);
    }

    public void delete(long id) {
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            Persona persona = getbyId(id);

            if (persona != null) {
                em.remove(persona);
                transaction.commit();
                System.out.println("Persona eliminata");
            } else {
                transaction.rollback();
                System.out.println("Persona: " + persona + " non trovata");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Errore nella cancellazione della persona");
        }
    }
}
