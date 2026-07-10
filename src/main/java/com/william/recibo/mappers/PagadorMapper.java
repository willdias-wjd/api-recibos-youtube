package com.william.recibo.mappers;

import com.william.recibo.domain.entities.Pagador;
import com.william.recibo.dto.requests.PagadorRequest;
import com.william.recibo.dto.responses.PagadorResponse;
import org.springframework.stereotype.Component;

@Component
public class PagadorMapper {

    public PagadorResponse paraPagadorResponse(Pagador pagador){
        return new PagadorResponse(
                pagador.getId(),
                pagador.getNomeCompleto()
        );
    }

    public Pagador paraPagadorEntity(PagadorRequest pagadorRequest){
        Pagador pagador = new Pagador();
        pagador.setNomeCompleto(pagadorRequest.nomeCompleto());
        pagador.setCpf(pagadorRequest.cpf());
        pagador.setRg(pagadorRequest.rg());
        return pagador;
    }
}
