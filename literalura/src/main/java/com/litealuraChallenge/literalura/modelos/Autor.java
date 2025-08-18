package com.litealuraChallenge.literalura.modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer anioNacimiento;
    private Integer anioFallecimiento;

    public Autor() {}

    public Autor(String nombre, Integer anioNacimiento, Integer anioFallecimiento) {
        this.nombre = nombre;
        this.anioNacimiento = anioNacimiento;
        this.anioFallecimiento = anioFallecimiento;
    }

    // Getters y setters...

    public boolean estabaVivoEn(int anio) {
        boolean despuesNacimiento = (anioNacimiento == null) || (anio >= anioNacimiento);
        boolean antesFallecimiento = (anioFallecimiento == null) || (anioFallecimiento >= anio);
        return despuesNacimiento && antesFallecimiento;
    }

    @Override
    public String toString() {
        String vida = (anioNacimiento != null ? anioNacimiento : "?") + " - " +
                (anioFallecimiento != null ? anioFallecimiento : "Vivo");
        return nombre + " (" + vida + ")";
    }
}

