package com.william.recibo.dto.requests;

public record RecebedorRequest(
        String nomeCompleto,
        String rg,
        String cpf
) {
}
