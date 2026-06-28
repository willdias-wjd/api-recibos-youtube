package com.william.recibo.dto.responses;

import java.math.BigDecimal;

public record ReciboResponse(
    Long id,
    BigDecimal valor,
    String valorPorExtenso,
    Integer numeroRecibo,
    String descricao,
    PagadorResponse pagador,
    RecebedorResponse recebedor
) { }
