package com.william.recibo.services;

import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;

public interface ReciboService {
    ReciboResponse gerarRecibo(ReciboRequest request);
}
