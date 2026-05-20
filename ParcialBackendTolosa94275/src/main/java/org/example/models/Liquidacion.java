package org.example.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "LIQUIDACIONES")
public class Liquidacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ID_TARJETA")
    private Tarjeta tarjeta;

    private int mes;
    private int anio;
    private float total_a_pagar;
    private float total_consumos;
    private float total_impuestos;
    private float total_descuentos;
}
