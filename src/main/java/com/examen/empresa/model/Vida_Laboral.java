package com.examen.empresa.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.examen.empresa.model.enums.Contrato;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vida_laboral")
@NoArgsConstructor
@Data
public class Vida_Laboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long persona_id;

    private Long trabajo_id;

    private LocalDate anho_fiscal;
    
    @Enumerated(EnumType.STRING)
    private Contrato tipo_contrato;

    private BigDecimal salario_bruto_anual;    

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(name = "persona",
        joinColumns = @JoinColumn(name = "id"),
        inverseJoinColumns = @JoinColumn(name = "persona_id"))
    private List<Persona> persona;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(name = "trabajo",
        joinColumns = @JoinColumn(name = "id"),
        inverseJoinColumns = @JoinColumn(name = "trabajo_id"))
    private List<Trabajo> trabajo;
}
