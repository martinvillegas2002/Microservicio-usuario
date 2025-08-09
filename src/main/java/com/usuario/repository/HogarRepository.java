package com.usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.usuario.model.Hogar;


public interface HogarRepository extends JpaRepository<Hogar, Integer>{
   Hogar findByNombre(String nombre);
}
