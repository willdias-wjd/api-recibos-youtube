package com.william.recibo.dto.requests;

public record PagadorRequest(
        String nomeCompleto,
        String rg,
        String cpf
) {
}
