package com.william.recibo.dto.responses;

import java.math.BigDecimal;

public record ReciboResponse(
    BigDecimal valor,
    String valorPorExtenso,
    Integer numeroRecibo,
    String descricao,
    PagadorResponse pagador,
    RecebedorResponse recebedor
) { }
