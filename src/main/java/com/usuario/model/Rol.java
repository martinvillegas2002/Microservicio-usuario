package com.usuario.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.OneToMany;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Rol {

    @Id//LLAVE PRIMARIA  
    @GeneratedValue(strategy = GenerationType.IDENTITY)//GENERADO AUTOMATICO
    
    private int id;
    private String nombre;

//RELACION UNO A MUCHOS (un rol tiene muchos usuarios)
    @OneToMany(mappedBy = "rol")    //En minuscula ya que hace referencia a un objeto
    @JsonBackReference ("usuario-rol")//PUNTO DE CORTE PARA QUE NO ME CITE TODOS LOS MEDICOS Asociados 
    private List<Usuario> usuarios; //La clase rol tiene muchos usuarios he ahi por que la LISTA
    
}
