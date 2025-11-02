package com.mystore.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mystore.usuarios.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
