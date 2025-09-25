package kevinramil.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Set;

// ENTITÀ
@Entity
@DiscriminatorValue("GARA_DI_ATLETICA")
public class GaraDiAtletica extends Evento {
    @ManyToMany
    @JoinTable(
            name = "gara_atletica_atletica",
            joinColumns = @JoinColumn(name = "gara_id"),
            inverseJoinColumns = @JoinColumn(name = "persona_id")
    )
    private Set<Persona> atleti;

    @ManyToOne
    private Persona vincitore;

    // LISTA COSTRUTTORI
    public GaraDiAtletica(String titolo, LocalDate dataInizioEvento, String descrizione, String tipoEvento, int numMaxPartecipanti,
                          Set<Persona> atleti, Persona vincitore) {
        super(titolo, dataInizioEvento, descrizione, tipoEvento, numMaxPartecipanti);
        this.atleti = atleti;
        this.vincitore = vincitore;
    }

    public GaraDiAtletica() {
    }

    public Set<Persona> getAtleti() {
        return atleti;
    }

    public Persona getVincitore() {
        return vincitore;
    }
}
