package org.example.services;

import com.opencsv.bean.CsvToBeanBuilder;
import jakarta.persistence.EntityManager;
import org.example.models.Tarjeta;
import org.example.repositories.TarjetaRepository;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ImportadorCSV {
    private EntityManager entityManager;
    private TarjetaRepository tarjetaRepository;

    public ImportadorCSV(EntityManager entityManager) {
        this.entityManager = entityManager;
        this.tarjetaRepository = new TarjetaRepository(entityManager);
    }

    public void importarTarjetas(String rutaArchivo) {
        // Lógica de lectura del CSV y persistencia a implementar.
        try (Reader reader = Files.newBufferedReader(Path.of(rutaArchivo))) {
            List<Tarjeta> tarjetas = new CsvToBeanBuilder<Tarjeta>(reader)
                    .withType(Tarjeta.class)
                    .withSeparator(';')
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();

            tarjetas.forEach(tarjeta -> tarjetaRepository.crearTarjeta(tarjeta));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
