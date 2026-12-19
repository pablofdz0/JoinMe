package com.tfg.joinme.model;

import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
public class Viaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario propietario;


    private String nombre;
    private String destino;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;



    protected Viaje(){
    }

    public Viaje(String nombre, String destino, LocalDate fechaInicio, LocalDate fechaFin, Usuario propietario)
    {
        this.nombre = nombre;
        this.destino = destino;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.propietario = propietario;
    }



    public String getNombre(){
        return this.nombre;
    }

    public String getDestino(){
        return this.destino;
    }

    public LocalDate getFechaInicio(){
        return this.fechaInicio;
    }

    public LocalDate getFechaFin(){
        return this.fechaFin;
    }

    public Usuario getUsuario(){ return this.propietario; }

}
