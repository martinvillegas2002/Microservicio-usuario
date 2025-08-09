package com.usuario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usuario.model.Rol;
import com.usuario.service.RolService;


@RestController
@RequestMapping("/roles")
public class RolController {
    @Autowired// para INYECTAR servicios del REPOSITORIO 
    private RolService rolService;

//ALMACENA 
    @PostMapping
    public String almacenar(@RequestBody Rol rol){ //OJO: el nombre de almacenar acá no necesariamente tiene q ser el mismo del SERVICIO
        return rolService.almacenar(rol); //En cambio acá SI estas referenciando el METODO del SERVICIO 
    }
//LISTAR 
    @GetMapping
    public List<Rol> listar(){
        return rolService.listar();
        
    }

}
