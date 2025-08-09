package com.usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.usuario.model.Rol;


public interface RolRepository  extends JpaRepository<Rol, Integer>{
    Rol findByNombre(String nombre);
}
