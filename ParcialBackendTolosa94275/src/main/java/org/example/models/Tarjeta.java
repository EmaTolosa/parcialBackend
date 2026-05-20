package org.example.models;

import com.opencsv.bean.CsvBindByName;
import jakarta.persistence.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TARJETAS")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CsvBindByName
    private String numero;
    @CsvBindByName
    private String titular;
    @CsvBindByName
    private Float limite_credito;
}
