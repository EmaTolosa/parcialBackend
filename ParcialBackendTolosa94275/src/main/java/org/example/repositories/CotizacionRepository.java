package org.example.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.models.Cotizacion;

import java.util.List;

public class CotizacionRepository {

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

    public CotizacionRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void crearCotizacion(Cotizacion cotizacion) {
        entityManager.getTransaction().begin();
        entityManager.persist(cotizacion);
        entityManager.getTransaction().commit();
    }

    public Cotizacion buscarCotizacion(String moneda) {
        return entityManager.find(Cotizacion.class, moneda);
    }

    public void actualizarCotizacion(Cotizacion cotizacion) {
        entityManager.getTransaction().begin();
        entityManager.merge(cotizacion);
        entityManager.getTransaction().commit();
    }

    public void eliminarCotizacion(String moneda) {
        entityManager.getTransaction().begin();
        Cotizacion cotizacion = entityManager.find(Cotizacion.class, moneda);
        entityManager.remove(cotizacion);
        entityManager.getTransaction().commit();
    }

    // Añadimos la consulta para retornar todos los registros de la clase en la base de datos.
    public List<Cotizacion> traerCotizaciones() {
        return entityManager.createQuery("SELECT c FROM Cotizacion c", Cotizacion.class)
                .getResultList();
    }
}
