package u4w3d4;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import u4w3d4.dao.EventoDAO;
import u4w3d4.entities.Concerto;
import u4w3d4.enums.Genere;
import u4w3d4.enums.TipoEvento;

import java.time.LocalDate;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("u4w3d4");
        EntityManager em = emf.createEntityManager();

        EventoDAO dao = new EventoDAO(em);

        System.out.println("\n");

        // CREAZIONE CONCERTO
        Concerto c1 = new Concerto("Test Concerto", LocalDate.of(2026, 3, 26), "Descrizione del concerto", TipoEvento.PUBBLICO, 100, Genere.ROCK, true);

        // SALVATAGGIO
        // dao.save(c1);

        //  concerti in streaming
        List<Concerto> streaming = dao.getConcertiInStreaming(true);

        System.out.println("\nConcerti in streaming:");
        streaming.forEach(c -> System.out.println(c.getTitolo()));

        // concerti ROCK
        List<Concerto> rock = dao.getConcertiPerGenere(Genere.ROCK);

        System.out.println("\nConcerti ROCK:");
        rock.forEach(c -> System.out.println(c.getTitolo()));

        // CHIUSURA
        em.close();
        emf.close();
    }
}