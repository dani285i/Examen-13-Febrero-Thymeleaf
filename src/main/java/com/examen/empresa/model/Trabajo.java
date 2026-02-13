package com.examen.empresa.model;

import java.util.List;

import com.examen.empresa.model.enums.Sector;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "trabajo")
@NoArgsConstructor
@Data
public class Trabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre_puesto;

    @Enumerated(EnumType.STRING)
    private Sector puesto;

    @OneToMany(mappedBy = "trabajo")
    private List<Vida_Laboral> vida_laboral;

}
