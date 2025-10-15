package br.com.judev.farmacia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CargoDto(
        @NotBlank
        String nomeCargo) {
}
