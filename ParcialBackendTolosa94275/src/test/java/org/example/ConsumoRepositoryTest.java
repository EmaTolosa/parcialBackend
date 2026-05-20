package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.models.Consumo;
import org.example.models.Tarjeta;
import org.example.repositories.ConsumoRepository;
import org.example.repositories.TarjetaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ConsumoRepositoryTest {

    EntityManagerFactory entityManagerFactory;
    EntityManager entityManager;
    ConsumoRepository consumoRepository;
    TarjetaRepository tarjetaRepository;
    Tarjeta tarjeta;

    @BeforeEach
    void setUp() {
        entityManagerFactory = Persistence.createEntityManagerFactory("tarjetasPU");
        entityManager = entityManagerFactory.createEntityManager();

        consumoRepository = new ConsumoRepository(entityManager);

        tarjetaRepository = new TarjetaRepository(entityManager);
        tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        tarjetaRepository.crearTarjeta(tarjeta);
    }

    @Test
    public void crearConsumo() {
        // Arrange:
        Consumo consumo = new Consumo(null, tarjeta, 1000f, 1, 5, 2026, "SUPERMERCADO", "ARS");

        // Act:
        consumoRepository.crearConsumo(consumo);

        // Assert:
        assertNotNull(consumo.getId());
    }

    @Test
    public void buscarConsumo() {
        // Arrange:
        Consumo consumo = new Consumo(null, tarjeta, 1000f, 1, 5, 2026, "SUPERMERCADO", "ARS");
        consumoRepository.crearConsumo(consumo);

        // Act:
        Consumo consumoEncontrado = consumoRepository.buscarConsumo(consumo.getId());

        // Assert:
        assertNotNull(consumoEncontrado);
    }

    @Test
    public void actualizarConsumo() {
        // Arrange:
        Consumo consumo = new Consumo(null, tarjeta, 1000f, 1, 5, 2026, "SUPERMERCADO", "ARS");
        consumoRepository.crearConsumo(consumo);
        Long idConsumo = consumo.getId();
        consumo.setRubro("COMBUSTIBLE");

        // Act:
        consumoRepository.actualizarConsumo(consumo);
        Consumo consumoEncontrado = consumoRepository.buscarConsumo(idConsumo);

        // Assert:
        assertEquals("COMBUSTIBLE", consumoEncontrado.getRubro());
    }

    @Test
    public void eliminarConsumo() {
        // Arrange:
        Consumo consumo = new Consumo(null, tarjeta, 1000f, 1, 5, 2026, "SUPERMERCADO", "ARS");
        consumoRepository.crearConsumo(consumo);
        Long idConsumo = consumo.getId();

        // Act:
        consumoRepository.eliminarConsumo(idConsumo);

        // Assert:
        assertNull(consumoRepository.buscarConsumo(idConsumo));
    }

    @Test
    public void traerConsumos() {
        // Arrange:
        Consumo consumo1 = new Consumo(null, tarjeta, 1000f, 1, 5, 2026, "SUPERMERCADO", "ARS");
        Consumo consumo2 = new Consumo(null, tarjeta, 2000f, 2, 5, 2026, "COMBUSTIBLE", "ARS");
        consumoRepository.crearConsumo(consumo1);
        consumoRepository.crearConsumo(consumo2);

        // Act:
        List<Consumo> listaConsumos = consumoRepository.traerConsumos();

        // Assert:
        assertFalse(listaConsumos.isEmpty());
    }

    @Test
    public void buscarConsumosPorAnioMes() {
        // Arrange:
        Consumo consumo1 = new Consumo(null, tarjeta, 1000f, 1, 6, 2026, "SUPERMERCADO", "ARS");
        Consumo consumo2 = new Consumo(null, tarjeta, 2000f, 2, 5, 2026, "COMBUSTIBLE", "ARS");
        consumoRepository.crearConsumo(consumo1);
        consumoRepository.crearConsumo(consumo2);
        int anio = consumo1.getAnio();
        int mes = consumo1.getMes();

        // Act:
        List<Consumo> listaConsumos = consumoRepository.buscarConsumosPorAnioMes(tarjeta, anio, mes);

        // Assert:
        assertTrue(listaConsumos.contains(consumo1));
        assertFalse(listaConsumos.contains(consumo2));
    }
}