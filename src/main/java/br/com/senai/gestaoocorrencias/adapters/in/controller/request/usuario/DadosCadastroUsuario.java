package br.com.senai.gestaoocorrencias.adapters.in.controller.request.usuario;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.Perfil;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosCadastroUsuario(
        @NotBlank
        String nome,

        @NotBlank
        String login,

        @NotBlank
        @Pattern(regexp = ".{8,}")
        String senha,

        @NotNull
        Perfil perfil) {
}