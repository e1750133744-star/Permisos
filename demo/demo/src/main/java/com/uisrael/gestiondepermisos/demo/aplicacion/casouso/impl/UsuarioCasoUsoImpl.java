package com.uisrael.gestiondepermisos.demo.aplicacion.casouso.impl;

import java.util.List;

import com.uisrael.gestiondepermisos.demo.aplicacion.casouso.entrada.IUsuarioCasoUso;
import com.uisrael.gestiondepermisos.demo.dominio.entidades.Usuario;
import com.uisrael.gestiondepermisos.demo.dominio.repositorio.IUsuarioRepository;

public class UsuarioCasoUsoImpl implements IUsuarioCasoUso {

	private final IUsuarioRepository repositorio;

	public UsuarioCasoUsoImpl(IUsuarioRepository repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Usuario guardar(Usuario usuario) {
		return repositorio.guardar(usuario);

	}

	@Override
	public Usuario buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
	}

	@Override
	public List<Usuario> listar() {
		return repositorio.listar();

	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);

	}
}
