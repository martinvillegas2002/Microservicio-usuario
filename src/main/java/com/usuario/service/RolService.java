package com.usuario.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.usuario.model.Rol;
import com.usuario.repository.RolRepository;



@Service
public class RolService {
    @Autowired //Para INYECTAR servicios del REPOSITORIO 
    private RolRepository especialidadRepository;

//ALMACENAR sin que se repita el mismo nombre 
//Es como hacer un INSERT INTO ESPECIALIDAD
    public String almacenar(Rol especialidad) {

        Rol validacion = especialidadRepository.findByNombre(especialidad.getNombre());

        if(validacion == null){
            especialidadRepository.save(especialidad);
            return "Rol almacenado correctamente";
        }else{
            return "Rol" + especialidad.getNombre() + "Ya se encuentra ingresado";

        }
    }
//LISTAR
    public List<Rol> listar(){
        return especialidadRepository.findAll();

    }
}
