package com.usuario.model;

import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hogar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String direccion;
    private String comuna;
    private String region;
    
// RELACION ENTIDADES
    // Con usuario
    @OneToMany(mappedBy = "hogar")    //En minuscula ya que hace referencia a un objeto
    @JsonManagedReference// Marca el campo que si quieres incluir en el JSON por eso esta arriba de la lista 
    private List<Usuario> usuarios; //La clase usuario puede tener mas de una tarjeta he ahi por que la LISTA
    



}
    