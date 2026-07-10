package com.william.recibo.mappers;

import com.william.recibo.domain.entities.Pagador;
import com.william.recibo.domain.entities.Recebedor;
import com.william.recibo.domain.entities.Recibo;
import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReciboMapper {

    @Autowired
    private PagadorMapper pagadorMapper;

    @Autowired
    private RecebedorMapper recebedorMapper;

    public Recibo paraReciboEntity(ReciboRequest reciboRequest, String valorPorExtenso, Pagador pagador, Recebedor recebedor){
        Recibo recibo = new Recibo();
        recibo.setValor(reciboRequest.valor());
        recibo.setNumeroRecibo(reciboRequest.numeroRecibo());
        recibo.setDescricao(reciboRequest.descricao());
        recibo.setPagador(pagador);
        recibo.setRecebedor(recebedor);
        recibo.setValorPorExtenso(valorPorExtenso);

        return recibo;
    }

    public ReciboResponse paraReciboResponse(Recibo recibo){
        return new ReciboResponse(
                recibo.getId(),
                recibo.getValor(),
                recibo.getValorPorExtenso(),
                recibo.getNumeroRecibo(),
                recibo.getDescricao(),
                pagadorMapper.paraPagadorResponse(recibo.getPagador()),
                recebedorMapper.paraRecebedorResponse(recibo.getRecebedor())
        );
    }
}
