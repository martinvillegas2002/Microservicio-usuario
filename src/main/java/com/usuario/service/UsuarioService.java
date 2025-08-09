package com.usuario.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.usuario.model.Hogar;
import com.usuario.model.Rol;
import com.usuario.model.Usuario;
import com.usuario.repository.HogarRepository;
import com.usuario.repository.RolRepository;
import com.usuario.repository.UsuarioRepository;


@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository; //Inyectamos el repositorio de usuario
    @Autowired
    private RolRepository rolRepository;//Inyectamos el repositorio de rol
    @Autowired
    private HogarRepository hogarRepository; //Inyectamos el repositorio de hogar


//ALMACENAR
    public String almacenar(Usuario medico){
        if(usuarioRepository.existsById(medico.getRut())){
            return "El rut ingresado ya existe";

        }else{
            usuarioRepository.save(medico);
            return "Usuario ingresado con exito";

        }  
    }
//ELIMINAR USUARIO 
    public String eliminarUsuario(String rut) {
        if (!usuarioRepository.existsById(rut)) {
            return "El rut ingresado no existe";
        } else {
            usuarioRepository.deleteById(rut);
            return "Usuario con rut: " + rut + " eliminado con éxito";
        }
    }

//LISTAR
    public List<Usuario> listar(){
        return usuarioRepository.findAll();

    }

//ASIGNAR ROL
    public String asignarRol(String rut, int id){

        //En este apartado queremos saber si existe o no el medico y la especialidad
        if(!usuarioRepository.existsById(rut)){  // con la expresion ! validamos lo contrario a lo que aparece. En este caso queremos saber cuando NO existe un usuario 
            return "El rut ingresado no existe";
        } else if(!rolRepository.existsById(id)){
            return "La especialidad ingresada no existe";

        //En este apartado, al tratarse de un else que verifica que el medico y la especialidad exista, le agregamos el rol al usuario  
        } else {
            //Aca los "llamamos" con el get. Recordar que usamos herramientas del Repositorio 
            Usuario usuario = usuarioRepository.findById(rut).get();
            Rol rol = rolRepository.findById(id).get();

            usuario.setRol(rol); //Aca modificamos con el Set
            usuarioRepository.save(usuario); //Aca guardamos con el save (Herramienta del repositorio)
            return
            "Rol: " + rol.getNombre() 
            + " asignado correctamente a usuario: " + usuario.getNombre() + " " +  usuario.getApellido() 
            ;
        }
    }

//MÉTODO PARA ELIMINAR ROL
    public String eliminarRol(String rut, int id) {
        if (!usuarioRepository.existsById(rut)) {
            return "El rut ingresado no existe";
        } else if (!rolRepository.existsById(id)) {
            return "La especialidad ingresada no existe";
        } else {
            Usuario usuario = usuarioRepository.findById(rut).get();
            Rol rol = rolRepository.findById(id).get();

            // Verifico que efectivamente tenga esa especialidad antes de quitarla
            if (usuario.getRol() == null || usuario.getRol().getId() != id) {
                return "El usuario no tiene asignada la especialidad: " + rol.getNombre();
            }

            usuario.setRol(null);
            usuarioRepository.save(usuario);

            return "Especialidad: " + rol.getNombre() +
                   " eliminada correctamente del usuario: " +
                   usuario.getNombre() + " " + usuario.getApellido();
        }
    }


//ASIGNAR HOGAR
  public String asignarHogar(String rut, int id){

        //1) Verificar existencia de usuario y hogar
        if(!usuarioRepository.existsById(rut)){  
            return "El rut ingresado no existe";
        } else if(!rolRepository.existsById(id)){
            return "La especialidad ingresada no existe";

        //2) Si ambos existen, asignar hogar al usuario
        } else {
        //3) Llamamos a los objetos con el get
            Usuario usuario = usuarioRepository.findById(rut).get();
            Hogar hogar = hogarRepository.findById(id).get();
        //4) Modificamos y guardamos
            usuario.setHogar(hogar); 
            usuarioRepository.save(usuario); 
            return
            "Hogar: " + hogar.getNombre() + " asignado correctamente a usuario: " + usuario.getNombre() + " " +usuario.getApellido() 
            ;
        }  
}

//BORRAR UN HOGAR ASIGNADO A UN USUARIO
    public String eliminarHogar(String rut, int id) {
        if (!usuarioRepository.existsById(rut)) {
            return "El rut ingresado no existe";
        } else if (!hogarRepository.existsById(id)) {
            return "El hogar ingresado no existe";
        } else {
            Usuario usuario = usuarioRepository.findById(rut).get();
            Hogar hogar = hogarRepository.findById(id).get();

            // Verifico que el usuario tenga ese hogar asignado
            if (usuario.getHogar() == null || usuario.getHogar().getId() != id) {
                return "El usuario no tiene asignado el hogar: " + hogar.getNombre();
            }

            usuario.setHogar(null);
            usuarioRepository.save(usuario);

            return "Hogar: " + hogar.getNombre() +
                   " eliminado correctamente del usuario: " +
                   usuario.getNombre() + " " + usuario.getApellido();
        }
    }

}