package br.com.senai.gestaoocorrencias.adapters.in.controller.request.turma;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.Turno;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroTurma(
        @NotBlank
        String nomeTurma,

        @NotNull
        Turno turno,

        @NotNull
        Integer ano,

        @NotNull
        Integer semestre) {
}