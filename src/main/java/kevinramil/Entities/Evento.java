package kevinramil.Entities;

import jakarta.persistence.*;

import java.time.LocalDate;

// ENTITY
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_di_evento")
@Table(name = "evento")
public class Evento {
    @Id
    @GeneratedValue
    private long id;

    @Column(name = "titolo")
    private String titolo;

    @Column(name = "data_inizio_evento")
    private LocalDate dataInizioEvento;

    @Column(name = "descrizione")
    private String descrizione;

    @Column(name = "tipo_evento")
    private String tipoEvento;

    @Column(name = "numero_max_partecipanti")
    private int numMaxPartecipanti;

    //LISTA COSTRUTTORI
    public Evento(String titolo, LocalDate dataInizioEvento, String descrizione, String tipoEvento, int numMaxPartecipanti) {
        this.titolo = titolo;
        this.dataInizioEvento = dataInizioEvento;
        this.descrizione = descrizione;
        this.tipoEvento = tipoEvento;
        this.numMaxPartecipanti = numMaxPartecipanti;
    }

    // COSTRUTTORE VUOTO
    public Evento() {
    }

    // GETTER/SETTER
    public long getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataInizioEvento() {
        return dataInizioEvento;
    }

    public void setDataInizioEvento(LocalDate dataInizioEvento) {
        this.dataInizioEvento = dataInizioEvento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(String tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public int getNumMaxPartecipanti() {
        return numMaxPartecipanti;
    }

    public void setNumMaxPartecipanti(int numMaxPartecipanti) {
        this.numMaxPartecipanti = numMaxPartecipanti;
    }
}
