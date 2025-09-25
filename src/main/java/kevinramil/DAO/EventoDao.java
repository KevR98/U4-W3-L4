package kevinramil.DAO;

import jakarta.persistence.EntityManager;
import kevinramil.Entities.Concerto;

import java.util.List;

public class EventoDao {
    private EntityManager em;

    public EventoDao(EntityManager em) {
        this.em = em;
    }

    // JPQL per getConcertiInStreaming
    public List<Concerto> getConcertiInStreaming(boolean streaming) {
        return em.createQuery("SELECT c FROM Concerto c WHERE c.inStreaming = :stream", Concerto.class)
                .setParameter("stream", streaming)
                .getResultList();
    }

    // JPQL per getConcertiPerGenere
    public List<Concerto> getConcertiPerGenere(String genere) {
        return em.createQuery("SELECT c FROM Concerto c WHERE c.genere = :gen", Concerto.class)
                .setParameter("gen", genere)
                .getResultList();
    }
}
