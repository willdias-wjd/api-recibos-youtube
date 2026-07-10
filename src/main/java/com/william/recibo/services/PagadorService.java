package com.william.recibo.services;

import com.william.recibo.domain.entities.Pagador;
import com.william.recibo.dto.requests.PagadorRequest;

public interface PagadorService {
    Pagador obterOuCriarPagador(PagadorRequest request);
}
