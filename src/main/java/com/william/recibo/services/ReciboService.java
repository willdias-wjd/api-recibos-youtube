package com.william.recibo.services;

import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;

import java.util.List;

public interface ReciboService {
    ReciboResponse gerarRecibo(ReciboRequest request);
    List<ReciboResponse> listarRecibos();
    ReciboResponse buscarReciboPorId(long id);
    void excluirRecibo(long id);
}
