package com.usuario.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.usuario.model.Hogar;
import com.usuario.repository.HogarRepository;

@Service
public class HogarService {
    @Autowired
    private HogarRepository hogarRepository;

//ALMACENAR sin que se repita el mismo nombre 
    public String almacenar(Hogar hogar){
        if(hogarRepository.findByNombre(hogar.getNombre()) == null) {
            hogarRepository.save(hogar);
            return" Hogar " + hogar.getNombre() + " almacenado con exito";
        } else {
            return "Hogar " + hogar.getNombre() +" ya se encuentra almacenado";
        }
    }

//LISTAR 
    public List<Hogar> listar(){
        return hogarRepository.findAll();
    }


        
    
}
