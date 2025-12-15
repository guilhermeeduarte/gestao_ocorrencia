package br.com.senai.gestaoocorrencias.adapters.in.controller.request.ocorrencia;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record DadosRegistroOcorrencia(
        @NotNull
        Long turmaId,

        @NotNull
        Long alunoId,

        @NotNull
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate data,

        @NotNull
        @JsonFormat(pattern = "HH:mm")
        LocalTime hora,

        @NotNull
        Long categoriaId,

        @NotNull
        Long tipoId,

        @NotBlank
        String descricao) {
}