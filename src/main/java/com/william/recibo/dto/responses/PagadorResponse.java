package com.william.recibo.dto.responses;

public record PagadorResponse(
        String nomeCompleto,
        String rg,
        String cpf
) {
}
