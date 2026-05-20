package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.models.Cotizacion;
import org.example.repositories.CotizacionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CotizacionRepositoryTest {

    EntityManagerFactory entityManagerFactory;
    EntityManager entityManager;
    CotizacionRepository cotizacionRepository;

    @BeforeEach
    void setUp() {
        entityManagerFactory = Persistence.createEntityManagerFactory("tarjetasPU");
        entityManager = entityManagerFactory.createEntityManager();
        cotizacionRepository = new CotizacionRepository(entityManager);
    }

    @Test
    public void crearCotizacion() {
        // Arrange:
        Cotizacion cotizacion = new Cotizacion("GBP", 1950f);

        // Act:
        cotizacionRepository.crearCotizacion(cotizacion);

        // Assert:
        assertNotNull(cotizacionRepository.buscarCotizacion("GBP"));
    }

    @Test
    public void buscarCotizacion() {
        // Arrange:
        Cotizacion cotizacion = new Cotizacion("GBP", 1950f);
        cotizacionRepository.crearCotizacion(cotizacion);

        // Act:
        Cotizacion cotizacionEncontrada = cotizacionRepository.buscarCotizacion("GBP");

        // Assert:
        assertNotNull(cotizacionEncontrada);
    }

    @Test
    public void actualizarCotizacion() {
        // Arrange:
        Cotizacion cotizacion = new Cotizacion("GBP", 1950f);
        cotizacionRepository.crearCotizacion(cotizacion);
        cotizacion.setTasa_cambio(2000f);

        // Act:
        cotizacionRepository.actualizarCotizacion(cotizacion);
        Cotizacion cotizacionEncontrada = cotizacionRepository.buscarCotizacion("GBP");

        // Assert:
        assertEquals(2000f, cotizacionEncontrada.getTasa_cambio());
    }

    @Test
    public void eliminarCotizacion() {
        // Arrange:
        Cotizacion cotizacion = new Cotizacion("GBP", 1950f);
        cotizacionRepository.crearCotizacion(cotizacion);

        // Act:
        cotizacionRepository.eliminarCotizacion("GBP");

        // Assert:
        assertNull(cotizacionRepository.buscarCotizacion("GBP"));
    }

    @Test
    public void traerCotizaciones() {
        // Arrange:
        Cotizacion cotizacion1 = new Cotizacion("GBP", 1950f);
        Cotizacion cotizacion2 = new Cotizacion("JPY", 10f);
        cotizacionRepository.crearCotizacion(cotizacion1);
        cotizacionRepository.crearCotizacion(cotizacion2);

        // Act:
        List<Cotizacion> listaCotizaciones = cotizacionRepository.traerCotizaciones();

        // Assert:
        assertFalse(listaCotizaciones.isEmpty());
    }
}