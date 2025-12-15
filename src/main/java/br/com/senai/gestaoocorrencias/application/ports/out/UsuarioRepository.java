package br.com.senai.gestaoocorrencias.application.ports.out;

import br.com.senai.gestaoocorrencias.application.core.domain.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository {
    Usuario save(Usuario usuario);

    Optional<Usuario> findById(Long id);

    Optional<Usuario> findByLogin(String login);
}