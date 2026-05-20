package org.example.repositories;

import jakarta.persistence.EntityManager;
import org.example.models.Tarjeta;

import java.util.List;

public class TarjetaRepository {

    // Creamos un EntityManagerFactory indicándole el nombre de la unidad de persistencia "tarjetasPU"
    // según el archivo 'persistence.xml', para luego crear el EntityManager para realizar las operaciones
    // CRUD sobre las entidades, las cuales son según el JPA:
    //
    //      .persist(objeto) -> Create
    //      .find(Clase.class, id) -> Read
    //      .merge(objeto) -> Update
    //      .remove(objeto) -> Delete
    //
    // Las líneas de .begin() y .commit() son necesarias para iniciar una transacción y para cerrarla,
    // liberando el recurso de la base de datos. En una consulta de búsqueda, no es necesario hacerlo.

    private EntityManager entityManager;

    public TarjetaRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void crearTarjeta(Tarjeta tarjeta) {
        entityManager.getTransaction().begin();
        entityManager.persist(tarjeta);
        entityManager.getTransaction().commit();
    }

    public Tarjeta buscarTarjeta(Long id) {
        return entityManager.find(Tarjeta.class, id);
    }

    public void actualizarTarjeta(Tarjeta tarjeta) {
        entityManager.getTransaction().begin();
        entityManager.merge(tarjeta);
        entityManager.getTransaction().commit();
    }

    public void eliminarTarjeta(Long id) {
        entityManager.getTransaction().begin();
        Tarjeta tarjeta = entityManager.find(Tarjeta.class, id);
        entityManager.remove(tarjeta);
        entityManager.getTransaction().commit();
    }

    // Añadimos la consulta para retornar todos los registros de la clase en la base de datos.
    public List<Tarjeta> traerTarjetas() {
        return entityManager.createQuery("SELECT t FROM Tarjeta t", Tarjeta.class)
                .getResultList();
    }

    // Terminado el CRUD, a continuación consultas adicionales.
    // "Las tarjetas que no tienen liquidación para un año/mes específico."
    public List<Tarjeta> buscarTarjetasSinLiquidacionPorAnioMes(int anio, int mes) {
        return entityManager.createQuery("SELECT t FROM Tarjeta t WHERE NOT EXISTS (SELECT l FROM Liquidacion l WHERE l.tarjeta = t AND l.anio = :anio AND l.mes = :mes)", Tarjeta.class)
                .setParameter("anio", anio)
                .setParameter("mes", mes)
                .getResultList();
    }
}
