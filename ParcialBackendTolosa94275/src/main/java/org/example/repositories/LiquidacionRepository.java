package org.example.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.models.Liquidacion;

import java.util.List;

public class LiquidacionRepository {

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

    public LiquidacionRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void crearLiquidacion(Liquidacion liquidacion){
        entityManager.getTransaction().begin();
        entityManager.persist(liquidacion);
        entityManager.getTransaction().commit();
    }

    public Liquidacion buscarLiquidacion(Long id) {
        return entityManager.find(Liquidacion.class, id);
    }

    public void actualizarLiquidacion(Liquidacion liquidacion) {
        entityManager.getTransaction().begin();
        entityManager.merge(liquidacion);
        entityManager.getTransaction().commit();
    }

    public void eliminarLiquidacion(Long id) {
        entityManager.getTransaction().begin();
        Liquidacion liquidacion = entityManager.find(Liquidacion.class, id);
        entityManager.remove(liquidacion);
        entityManager.getTransaction().commit();
    }

    // Añadimos la consulta para retornar todos los registros de la clase en la base de datos.
    public List<Liquidacion> traerLiquidaciones() {
        return entityManager.createQuery("SELECT l FROM Liquidacion l", Liquidacion.class)
                .getResultList();
    }

    // Terminado el CRUD, a continuación consultas adicionales.
    public Liquidacion buscarLiquidacionDeTarjetaPorAnioMes(String numeroTarjeta, int anio, int mes) {
        return entityManager.createQuery("SELECT l FROM Liquidacion l WHERE l.tarjeta.numero = :numeroTarjeta AND l.anio = :anio AND l.mes = :mes", Liquidacion.class)
                .setParameter("numeroTarjeta", numeroTarjeta)
                .setParameter("anio", anio)
                .setParameter("mes", mes)
                .getSingleResult();
    }
}
