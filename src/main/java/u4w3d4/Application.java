package u4w3d4;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import u4w3d4.dao.EventoDAO;
import u4w3d4.dao.PartitaDiCalcioDAO;
import u4w3d4.entities.Concerto;
import u4w3d4.entities.PartitaDiCalcio;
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
        dao.save(c1);

        //  concerti in streaming
        List<Concerto> streaming = dao.getConcertiInStreaming(true);

        System.out.println("\nConcerti in streaming:");
        streaming.forEach(c -> System.out.println(c.getTitolo()));

        // concerti ROCK
        List<Concerto> rock = dao.getConcertiPerGenere(Genere.ROCK);

        System.out.println("\nConcerti ROCK:");
        rock.forEach(c -> System.out.println(c.getTitolo()));


        // CREAZIONE PARTITE DI CALCIO

        PartitaDiCalcioDAO pCdao = new PartitaDiCalcioDAO(em);

        PartitaDiCalcio p1 = new PartitaDiCalcio("Partita 1",
                LocalDate.of(2026, 3, 26),
                "Descrizione 1",
                TipoEvento.PUBBLICO,
                100,
                "Squadra A",
                "Squadra B",
                "Squadra A",
                3,
                1
        );

        PartitaDiCalcio p2 = new PartitaDiCalcio(
                "Partita 2",
                LocalDate.of(2026, 3, 27),
                "Descrizione 2",
                TipoEvento.PUBBLICO,
                100,
                "Squadra C",
                "Squadra D",
                "Squadra D",
                1,
                2
        );

        PartitaDiCalcio p3 = new PartitaDiCalcio(
                "Partita 3",
                LocalDate.of(2026, 3, 28),
                "Descrizione 3",
                TipoEvento.PUBBLICO,
                100,
                "Squadra B",
                "Squadra F",
                "Squadra B",
                4,
                2
        );

        dao.save(p1);
        dao.save(p2);
        dao.save(p3);

        // Mostra Risultati partite
        System.out.println("Vittorie in casa:");
        List<PartitaDiCalcio> casa = dao.getPartiteVinteInCasa();
        casa.forEach(p -> System.out.println(p.getTitolo()));

        System.out.println("\nVittorie in trasferta:");
        List<PartitaDiCalcio> trasferta = dao.getPartiteVinteTrasferta();
        trasferta.forEach(p -> System.out.println(p.getTitolo()));

        // CHIUSURA
        em.close();
        emf.close();
    }
}