package com.usuario;

import java.util.List;
import java.util.Random;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import net.datafaker.Faker;
import com.usuario.model.Hogar;
import com.usuario.model.Rol;
import com.usuario.model.Usuario;
import com.usuario.repository.HogarRepository;
import com.usuario.repository.RolRepository;
import com.usuario.repository.UsuarioRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final HogarRepository hogarRepository;
    private final UsuarioRepository usuarioRepository;

    public DataLoader(RolRepository rolRepository, HogarRepository hogarRepository, UsuarioRepository usuarioRepository) {
        this.rolRepository = rolRepository;
        this.hogarRepository = hogarRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Faker faker = new Faker();
        Random random = new Random();

        // 1. Crear Roles
        for (int i = 0; i < 3; i++) {
            Rol rol = new Rol();
            rol.setNombre(faker.job().position());
            rolRepository.save(rol);
        }

        List<Rol> roles = rolRepository.findAll();

        // 2. Crear Hogares
        for (int i = 0; i < 5; i++) {
            Hogar hogar = new Hogar();
            hogar.setNombre("Hogar " + faker.name().lastName());
            hogar.setDireccion(faker.address().streetAddress());
            hogar.setComuna(faker.address().city());
            hogar.setRegion(faker.address().state());
            hogarRepository.save(hogar);
        }

        List<Hogar> hogares = hogarRepository.findAll();

        // 3. Crear Usuarios asignando Rol y Hogar aleatoriamente
        for (int i = 0; i < 50; i++) {
            Usuario usuario = new Usuario();
            usuario.setRut(faker.idNumber().valid());
            usuario.setNombre(faker.name().firstName());
            usuario.setApellido(faker.name().lastName());
            usuario.setEstado(faker.options().option("Activo", "Inactivo"));

            // Asignar un rol y un hogar aleatorio
            usuario.setRol(roles.get(random.nextInt(roles.size())));
            usuario.setHogar(hogares.get(random.nextInt(hogares.size())));

            usuarioRepository.save(usuario);
        }

        System.out.println("Datos ficticios insertados: Roles, Hogares y Usuarios.");
    }
}
