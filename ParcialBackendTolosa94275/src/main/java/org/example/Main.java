package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.repositories.ConsumoRepository;
import org.example.repositories.CotizacionRepository;
import org.example.repositories.LiquidacionRepository;
import org.example.repositories.TarjetaRepository;
import org.example.services.ImportadorCSV;

public class Main {
    public static void main(String[] args) {
        // Creamos el EntityManager para pasárselo a los repositorios.
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("tarjetasPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        System.out.println("- Conexión exitosa.");

        // Instanciamos e importamos el archivo .csv (si corresponde).
        ImportadorCSV importadorCSV = new ImportadorCSV(entityManager);
        importadorCSV.importarTarjetas("src/main/resources/archivo.csv"); // Modificar el nombre del archivo.
        System.out.println("- Importación exitosa.");

        // Instanciamos los repositorios para poder usarlos.
        TarjetaRepository tarjetaRepository = new TarjetaRepository(entityManager);
        ConsumoRepository consumoRepository = new ConsumoRepository(entityManager);
        CotizacionRepository cotizacionRepository = new CotizacionRepository(entityManager);
        LiquidacionRepository liquidacionRepository = new LiquidacionRepository(entityManager);

        // Cerramos ambos objetos.
        entityManagerFactory.close();
        entityManager.close();
    }
}