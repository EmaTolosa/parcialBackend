package org.example.repositories;

import jakarta.persistence.EntityManager;
import org.example.models.Consumo;
import org.example.models.Tarjeta;

import java.util.List;

public class ConsumoRepository {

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

    public ConsumoRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void crearConsumo(Consumo consumo) {
        entityManager.getTransaction().begin();
        entityManager.persist(consumo);
        entityManager.getTransaction().commit();
    }

    public Consumo buscarConsumo(Long id) {
        return entityManager.find(Consumo.class, id);
    }

    public void actualizarConsumo(Consumo consumo) {
        entityManager.getTransaction().begin();
        entityManager.merge(consumo);
        entityManager.getTransaction().commit();
    }

    public void eliminarConsumo(Long id) {
        entityManager.getTransaction().begin();
        Consumo consumo = entityManager.find(Consumo.class, id);
        entityManager.remove(consumo);
        entityManager.getTransaction().commit();
    }

    // Añadimos la consulta para retornar todos los registros de la clase en la base de datos.
    public List<Consumo> traerConsumos() {
        return entityManager.createQuery("SELECT c FROM Consumo c", Consumo.class)
                .getResultList();
    }

    // Terminado el CRUD, a continuación consultas adicionales.
    // "Consumos de una tarjeta que correspondan a un año y un mes específico."
    public List<Consumo> buscarConsumosPorAnioMes(Tarjeta tarjeta, int anio, int mes) {
        return entityManager.createQuery("SELECT c FROM Consumo c WHERE c.tarjeta = :tarjeta AND c.anio = :anio AND c.mes = :mes", Consumo.class)
                .setParameter("tarjeta", tarjeta)
                .setParameter("anio", anio)
                .setParameter("mes", mes)
                .getResultList();
    }
}
