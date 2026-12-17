package com.uisrael.gestiondepermisos.demo.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;

public interface IUsuarioRepository {

    Usuario guardar(Usuario usuario);

    Optional<Usuario> buscarPorId(int id);

    List<Usuario> listar();

    void eliminar(int id);

}