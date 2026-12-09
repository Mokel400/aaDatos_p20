package es.fplumara.dam.ad.p20;

import es.fplumara.dam.ad.p20.modelo.Moto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
public class Principal {

    public static void main(String[] args) {

        // Hibernate escribe sus mensajes a través de SLF4J (nivel warn en simplelogger.properties)
        System.setProperty("org.jboss.logging.provider", "slf4j");
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("garaje");
             EntityManager em = emf.createEntityManager()) {
            System.out.println("Conectado al Garaje Rueda Libre");
            buscar(em, 1L);
            buscar(em, 99L);
        }
    }
    private static void buscar(EntityManager em, Long id) {
        Moto moto = em.find(Moto.class, id);
        if (moto == null) {
            System.out.println("No hay ninguna moto con id " + id);
        } else {
            System.out.println("Encontrada: " + moto);
        }
    }
}

