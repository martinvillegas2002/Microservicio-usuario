package com.usuario.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usuario.model.Usuario;
import com.usuario.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    

//ALMACENAR
@PostMapping
    public String almacenar(@RequestBody Usuario usuario){
        return usuarioService.almacenar(usuario);

    }
//ELIMINAR USUARIO
    @DeleteMapping("/{rut}")
    public String eliminarUsuario(@PathVariable String rut) {
        return usuarioService.eliminarUsuario(rut);
    }

//LISTAR
@GetMapping
    public List<Usuario> listar(){
        return usuarioService.listar();
    }

//ASIGNAR ROL  
//OJO: no puedo tener 2 PostMapping en la misma ruta, la cual es /medicos de momento
@PostMapping("/asignar/{rut}/{id}") //Aca cambio la ruta y le doy variables con {}
    public String asignarEspecialidad(@PathVariable String rut, @PathVariable int id){ // Con PathVariable identificamos las variables de {} ya que viajan en la URL, los de arriba viajan en el "BODY"
        return usuarioService.asignarRol(rut, id);
    }

//ELIMINAR ROL 
    @DeleteMapping("/eliminar/{rut}/{id}")
    public String eliminarEspecialidad(@PathVariable String rut, @PathVariable int id) {
        return usuarioService.eliminarRol(rut, id);
    }    


//ASIGNAR HOGAR A USUARIO
@PostMapping("/asignarHogar/{rut}/{id}")
    public String asignarHogar(@PathVariable String rut, @PathVariable int id) {
        return usuarioService.asignarHogar(rut, id);
    }
 //ELIMINAR HOGAR 
    @DeleteMapping("/hogar/eliminar/{rut}/{id}")
    public String eliminarHogar(@PathVariable String rut, @PathVariable int id) {
        return usuarioService.eliminarHogar(rut, id);
    }

// PRUEBA PRUEBA PRUEBAAAAAA
    @GetMapping("/qa-test")
public String qaTest() {
    return "Endpoint de prueba para QA funcionando";
}


}

