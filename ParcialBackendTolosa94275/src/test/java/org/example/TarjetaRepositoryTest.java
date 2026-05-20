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

public class TarjetaRepositoryTest {

    // Un test unitario es un código para probar que la lógica de un método funcione correctamente.
    // Debe indicarse con el tag @Test así JUnit 5 lo reconoce y Maven lo ejecuta durante su ciclo de vida.
    // La estructura básica de un test es se basa en tres pasos:
    //
    //      1. Arrange: preparamos los datos.
    //      2. Act: ejecutamos el método.
    //      3. Assert: verificamos el resultado.
    //
    // Dentro del tercer paso podemos chequear distintas condiciones, entre ellas:
    //      - assertNotNull(valor): falla si el resultado es null.
    //      - assertNull(valor): falla si el resultado no es null.
    //      - assertEquals(valor esperado, valor actual): chequea dos valores.
    //      - assertTrue(condición): chequea una condición.
    //      - assertFalse(condición): chequea que una condición sea falsa.
    //
    // Como tarjetaRepository se utilizará en todos los tests que hagamos, creamos una variable
    // en esta clase Test y, en el método setUp() lo instanciamos. Al tener el tag @BeforeEach,
    // se va a instanciar uno nuevo antes de cada test.

    EntityManagerFactory entityManagerFactory;
    EntityManager entityManager;
    TarjetaRepository tarjetaRepository;

    @BeforeEach
    void setUp() {
        entityManagerFactory = Persistence.createEntityManagerFactory("tarjetasPU");
        entityManager = entityManagerFactory.createEntityManager();
        tarjetaRepository = new TarjetaRepository(entityManager);
    }

    @Test
    public void crearTarjeta() {
        // Arrange:
        Tarjeta tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);

        // Act:
        tarjetaRepository.crearTarjeta(tarjeta);

        // Assert:
        assertNotNull(tarjeta.getId());
    }

    @Test
    public void buscarTarjeta() {
        // Arrange:
        Tarjeta tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        tarjetaRepository.crearTarjeta(tarjeta);

        // Act:
        Tarjeta tarjetaEncontrada = tarjetaRepository.buscarTarjeta(tarjeta.getId());

        // Assert:
        assertNotNull(tarjetaEncontrada);
    }

    @Test
    public void actualizarTarjeta() {
        // Arrange:
        Tarjeta tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        tarjetaRepository.crearTarjeta(tarjeta);
        Long idTarjeta = tarjeta.getId();

        // Act:
        tarjeta.setTitular("Mauro Gutierrez");
        tarjetaRepository.actualizarTarjeta(tarjeta);

        // Assert:
        Tarjeta tarjetaEncontrada = tarjetaRepository.buscarTarjeta(idTarjeta);
        assertEquals("Mauro Gutierrez", tarjetaEncontrada.getTitular());
    }

    @Test
    public void eliminarTarjeta() {
        // Arrange:
        Tarjeta tarjeta = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        tarjetaRepository.crearTarjeta(tarjeta);
        Long idTarjeta = tarjeta.getId();

        // Act:
        tarjetaRepository.eliminarTarjeta(idTarjeta);

        // Assert:
        assertNull(tarjetaRepository.buscarTarjeta(idTarjeta));
    }

    @Test
    public void traerTarjetas() {
        // Arrange:
        Tarjeta tarjeta1 = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        Tarjeta tarjeta2 = new Tarjeta(null, "0987654321", "Mauro Gutierrez", 2000000f);
        tarjetaRepository.crearTarjeta(tarjeta1);
        tarjetaRepository.crearTarjeta(tarjeta2);

        // Act:
        List<Tarjeta> listaTarjetas = tarjetaRepository.traerTarjetas();

        // Assert:
        assertFalse(listaTarjetas.isEmpty());
    }

    @Test
    public void buscarTarjetasSinLiquidacionPorAnioMes() {
        // Arrange:
        Tarjeta tarjeta1 = new Tarjeta(null, "1234567890", "Jorge Lanata", 3000000f);
        Tarjeta tarjeta2 = new Tarjeta(null, "0987654321", "Mauro Gutierrez", 2000000f);
        tarjetaRepository.crearTarjeta(tarjeta1);
        tarjetaRepository.crearTarjeta(tarjeta2);

        LiquidacionRepository liquidacionRepository = new LiquidacionRepository(entityManager);
        Liquidacion liquidacionTarjeta1 = new Liquidacion(null, tarjeta1, 2, 2026, 300000f, 250000f, 40000f, 10000f);
        liquidacionRepository.crearLiquidacion(liquidacionTarjeta1);

        // Act:
        List<Tarjeta> listaTarjetas = tarjetaRepository.buscarTarjetasSinLiquidacionPorAnioMes(2026, 2);

        // Assert:
        assertTrue(listaTarjetas.contains(tarjeta2));
        assertFalse(listaTarjetas.contains(tarjeta1));
    }
}
