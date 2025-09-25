package kevinramil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Application {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("U4-W3-L4pu");

    public static void main(String[] args) {

        // Creo l'entity manager che gestirà tutte le operazioni con il database
        EntityManager em = emf.createEntityManager();

        // Una stampa per verificare che il database sia correttamente connesso
        System.out.println("Test per il controllo del server che sia connesso");
    }
}
