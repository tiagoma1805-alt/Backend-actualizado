package com.educe.proyecto.service;

import com.educe.proyecto.entity.Usuario;
import java.util.List;

public interface UsuarioService {

    Usuario crearUsuario(Usuario usuario);

    Usuario actualizarUsuario(Integer id, Usuario usuario);

    List<Usuario> listarUsuarios();

    void eliminarUsuario(Integer id);

    Usuario buscarPorId(Integer id);
}