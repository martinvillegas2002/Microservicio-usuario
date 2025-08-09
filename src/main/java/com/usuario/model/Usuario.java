package com.usuario.model;

import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    private String rut;
    private String nombre;
    private String apellido;
    private String estado;



// RELACION ENTIDADES
// De forma predeterminada JSON usa el nombre "defaultReference" para emparejar ambos. 
//Si tienes varias relaciones bidireccionales en la misma clase (por ejemplo también con Tarjeta o Hogar), todas comparten ese "defaultReference" y generan conflictos de tipos.
    

    //Con rol 
    @ManyToOne
    @JoinColumn(name="rol_id")
    private Rol rol; // usuario solo tiene un rol (muchos usuarios a un rol)
    
    //Con hogar
    @ManyToOne
    @JoinColumn(name="hogar_id")
    @JsonBackReference// Marca el campo que si quieres incluir en el JSON por eso esta arriba de la lista 
    private Hogar hogar; // usuario pertenece a un hogar (muchos usuarios a un hogar)


}
