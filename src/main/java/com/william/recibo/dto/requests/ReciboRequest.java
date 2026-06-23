package com.william.recibo.dto.requests;

import java.math.BigDecimal;

public record ReciboRequest(
        BigDecimal valor,
        Integer numeroRecibo,
        String descricao,
        PagadorRequest pagador,
        RecebedorRequest recebedor
) {
}
