package com.miapp.controller;

import com.miapp.model.Usuario;
import com.miapp.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @PostMapping
    public Usuario crear(@Valid @RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Long id) {
        Usuario usuario = service.buscarPorId(id);
        if (usuario == null) {
            throw new RuntimeException("El usuario con ID " + id + " no existe.");
        }
        return usuario;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        if (service.buscarPorId(id) == null) {
            throw new RuntimeException("No se puede eliminar: El usuario con ID " + id + " no existe.");
        }
        service.eliminar(id);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuario) {
        Usuario existente = service.buscarPorId(id);

        if (existente == null) {
            // Reemplaza el 'return null;' previo por la excepción
            throw new RuntimeException("No se puede actualizar: El usuario con ID " + id + " no existe.");
        }

        existente.setNombre(usuario.getNombre());
        existente.setApellido(usuario.getApellido());
        existente.setEdad(usuario.getEdad());

        return service.guardar(existente);
    }
}