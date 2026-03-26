package u4w3d4.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import u4w3d4.enums.TipoEvento;

import java.time.LocalDate;

@Entity
@Table(name = "partita_di_calcio")
@DiscriminatorValue("partita") // value stored in tipo_classe column
public class PartitaDiCalcio extends Evento {

    @Column(nullable = false)
    private String squadraDiCasa;

    @Column(nullable = false)
    private String squadraOspite;

    @Column(nullable = true) // null = draw!
    private String squadraVincente;

    @Column(name = "goalhome_team", nullable = false)
    private int numeroGolSquadraDiCasa;

    @Column(name = "goalguest_team", nullable = false)
    private int numeroGolSquadraOspite;

    // --- Empty constructor (always required by JPA!) ---
    public PartitaDiCalcio() {
    }

    // --- Full constructor ---
    public PartitaDiCalcio(String titolo, LocalDate dataEvento, String descrizione,
                           TipoEvento tipoEvento, int numeroMassimoPartecipanti,
                           String squadraDiCasa, String squadraOspite,
                           String squadraVincente, int goalsHome, int goalsAway) {
        // super() calls the Evento constructor — no need to repeat those fields!
        super(titolo, dataEvento, descrizione, tipoEvento, numeroMassimoPartecipanti);
        this.squadraDiCasa = squadraDiCasa;
        this.squadraOspite = squadraOspite;
        this.squadraVincente = squadraVincente;
        this.numeroGolSquadraDiCasa = goalsHome;
        this.numeroGolSquadraOspite = goalsAway;
    }

    // --- Getters ---
    public String getSquadraDiCasa() {
        return squadraDiCasa;
    }

    // --- Setters ---
    public void setSquadraDiCasa(String s) {
        this.squadraDiCasa = s;
    }

    public String getSquadraOspite() {
        return squadraOspite;
    }

    public void setSquadraOspite(String s) {
        this.squadraOspite = s;
    }

    public String getSquadraVincente() {
        return squadraVincente;
    }

    public void setSquadraVincente(String s) {
        this.squadraVincente = s;
    }

    public int getNumeroGolSquadraDiCasa() {
        return numeroGolSquadraDiCasa;
    }

    public void setNumeroGolSquadraDiCasa(int n) {
        this.numeroGolSquadraDiCasa = n;
    }

    public int getNumeroGolSquadraOspite() {
        return numeroGolSquadraOspite;
    }

    public void setNumeroGolSquadraOspite(int n) {
        this.numeroGolSquadraOspite = n;
    }
}