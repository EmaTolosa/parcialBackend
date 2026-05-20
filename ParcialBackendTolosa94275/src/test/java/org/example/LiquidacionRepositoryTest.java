package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.models.Liquidacion;
import org.example.models.Tarjeta;
import org.example.repositories.LiquidacionRepository;
import org.example.repositories.TarjetaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LiquidacionRepositoryTest {

    EntityManagerFactory entityManagerFactory;
    EntityManager entityManager;
    LiquidacionRepository liquidacionRepository;
    TarjetaRepository tarjetaRepository;
    Tarjeta tarjeta;

    @BeforeEach
    void setUp() {
        entityManagerFactory = Persistence.createEntityManagerFactory("tarjetasPU");
        entityManager = entityManagerFactory.createEntityManager();

        liquidacionRepository = new LiquidacionRepository(entityManager);

        tarjetaRepository = new TarjetaRepository(entityManager);
        tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        tarjetaRepository.crearTarjeta(tarjeta);
    }

    @Test
    public void crearLiquidacion() {
        // Arrange:
        Liquidacion liquidacion = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);

        // Act:
        liquidacionRepository.crearLiquidacion(liquidacion);

        // Assert:
        assertNotNull(liquidacion.getId());
    }

    @Test
    public void buscarLiquidacion() {
        // Arrange:
        Liquidacion liquidacion = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacion);

        // Act:
        Liquidacion liquidacionEncontrada = liquidacionRepository.buscarLiquidacion(liquidacion.getId());

        // Assert:
        assertNotNull(liquidacionEncontrada);
    }

    @Test
    public void actualizarLiquidacion() {
        // Arrange:
        Liquidacion liquidacion = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacion);
        Long idLiquidacion = liquidacion.getId();
        liquidacion.setTotal_a_pagar(500000f);

        // Act:
        liquidacionRepository.actualizarLiquidacion(liquidacion);
        Liquidacion liquidacionEncontrada = liquidacionRepository.buscarLiquidacion(idLiquidacion);

        // Assert:
        assertEquals(500000f, liquidacionEncontrada.getTotal_a_pagar());
    }

    @Test
    public void eliminarLiquidacion() {
        // Arrange:
        Liquidacion liquidacion = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacion);
        Long idLiquidacion = liquidacion.getId();

        // Act:
        liquidacionRepository.eliminarLiquidacion(idLiquidacion);

        // Assert:
        assertNull(liquidacionRepository.buscarLiquidacion(idLiquidacion));
    }

    @Test
    public void traerLiquidaciones() {
        // Arrange:
        Liquidacion liquidacion1 = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);
        Liquidacion liquidacion2 = new Liquidacion(null, tarjeta, 6, 2026, 400000f, 350000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacion1);
        liquidacionRepository.crearLiquidacion(liquidacion2);

        // Act:
        List<Liquidacion> listaLiquidaciones = liquidacionRepository.traerLiquidaciones();

        // Assert:
        assertFalse(listaLiquidaciones.isEmpty());
    }

    @Test
    public void buscarLiquidacionDeTarjetaPorAnioMes() {
        // Arrange:
        Liquidacion liquidacion1 = new Liquidacion(null, tarjeta, 5, 2026, 300000f, 250000f, 40000f, 10000f);
        Liquidacion liquidacion2 = new Liquidacion(null, tarjeta, 6, 2026, 400000f, 350000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacion1);
        liquidacionRepository.crearLiquidacion(liquidacion2);
        String numeroTarjeta = tarjeta.getNumero();

        // Act:
        Liquidacion liquidacionEncontrada = liquidacionRepository.buscarLiquidacionDeTarjetaPorAnioMes(numeroTarjeta, 2026, 5);

        // Assert:
        assertNotNull(liquidacionEncontrada);
        assertEquals(5, liquidacionEncontrada.getMes());
        assertEquals(2026, liquidacionEncontrada.getAnio());
    }
}