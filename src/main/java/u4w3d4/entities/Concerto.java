package u4w3d4.entities;

import jakarta.persistence.*;
import u4w3d4.enums.Genere;
import u4w3d4.enums.TipoEvento;

import java.time.LocalDate;

@Entity
@Table(name = "concerto")
@DiscriminatorValue("concerto")
public class Concerto extends Evento {
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genere genere;

    @Column(nullable = false)
    private boolean inStreaming;

    public Concerto() {
    }

    public Concerto(String titolo, LocalDate dataEvento, String descrizione,
                    TipoEvento tipoEvento, int numeroMassimoPartecipanti,
                    Genere genere, boolean inStreaming) {
        super(titolo, dataEvento, descrizione, tipoEvento, numeroMassimoPartecipanti);
        this.genere = genere;
        this.inStreaming = inStreaming;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public boolean isInStreaming() {
        return inStreaming;
    }

    public void setInStreaming(boolean inStreaming) {
        this.inStreaming = inStreaming;
    }
}
