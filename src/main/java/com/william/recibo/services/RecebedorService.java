package com.william.recibo.services;

import com.william.recibo.domain.entities.Recebedor;
import com.william.recibo.dto.requests.RecebedorRequest;

public interface RecebedorService {
    Recebedor obterOuCriarRecebedor(RecebedorRequest request);
}
