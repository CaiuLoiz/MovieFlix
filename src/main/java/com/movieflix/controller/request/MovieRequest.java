package com.movieflix.controller.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(
        @Schema(type = "string", description = "Nome do filme")
        @NotEmpty(message = "Nome do filme é obrigatório.")
        String title,
        @Schema(type = "string", description = "Descrição do filme")
        String description,
        @Schema(type = "date", description = "Data de lançamento do filme")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate releaseDate,
        @Schema(type = "double", description = "Score do filme")
        double rating,
        @Schema(type = "array", description = "Lista de código das categorias")
        List<Long> categories,
        @Schema(type = "array", description = "Lista de código dos streamings")
        List<Long> streamings
) {}
