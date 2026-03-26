package u4w3d4.entities;

import jakarta.persistence.*;
import u4w3d4.enums.TipoEvento;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "evento")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_classe")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // auto-generates a UUID for us
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String titolo;

    @Column(nullable = false)
    private LocalDate dataEvento; // LocalDate is perfect for dates without time

    @Column(nullable = true)
    private String descrizione;

    @Enumerated(EnumType.STRING) // stores "PUBBLICO" or "PRIVATO" as text in the DB
    @Column(nullable = false)
    private TipoEvento tipoEvento;

    @Column(name = "max_partecipanti", nullable = false)
    private int numeroMassimoPartecipanti;

    // --- Empty constructor (always required by JPA!) ---
    public Evento() {
    }

    // --- Full constructor ---
    public Evento(String titolo, LocalDate dataEvento, String descrizione,
                  TipoEvento tipoEvento, int numeroMassimoPartecipanti) {
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numeroMassimoPartecipanti = numeroMassimoPartecipanti;
    }

    // --- Getters ---
    public UUID getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    // --- Setters ---
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public int getNumeroMassimoPartecipanti() {
        return numeroMassimoPartecipanti;
    }

    public void setNumeroMassimoPartecipanti(int n) {
        this.numeroMassimoPartecipanti = n;
    }
}
