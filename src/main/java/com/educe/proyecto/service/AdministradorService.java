package com.educe.proyecto.service;

import com.educe.proyecto.entity.Administrador;
import com.educe.proyecto.repository.AdministradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository repo;

    public AdministradorService(AdministradorRepository repo) {
        this.repo = repo;
    }

    public Administrador guardar(Administrador administrador) {
        return repo.save(administrador);
    }

    public List<Administrador> listarTodos() {
        return repo.findAll();
    }

    public Administrador buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Administrador buscarPorCorreo(String correo) {
        return repo.findByCorreo(correo).orElse(null);
    }

    public List<Administrador> buscarPorRol(String rol) {
        return repo.findByRol(rol);
    }

    public List<Administrador> buscarPorEstado(String estado) {
        return repo.findByEstado(estado);
    }

    public List<Administrador> buscarPorNombre(String nombre) {
        return repo.findByNombreContainingIgnoreCase(nombre);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}