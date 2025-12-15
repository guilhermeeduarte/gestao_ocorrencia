package br.com.senai.gestaoocorrencias.adapters.out.repository.mapper;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.UsuarioEntity;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioEntityMapper {
    public UsuarioEntity toEntity(Usuario usuario) {
        return new UsuarioEntity(
                usuario.getId(),
                usuario.getNome(),
                usuario.getLogin(),
                usuario.getSenha(),
                usuario.getPerfil()
        );
    }

    public Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(
                entity.getId(),
                entity.getNome(),
                entity.getLogin(),
                entity.getSenha(),
                entity.getPerfil()
        );
    }
}