package br.com.senai.gestaoocorrencias.adapters.out.repository.entity;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.Perfil;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String login;

    private String senha;

    @Enumerated(EnumType.STRING)
    private Perfil perfil;
}