package com.william.recibo.mappers;

import com.william.recibo.domain.Pagador;
import com.william.recibo.domain.Recebedor;
import com.william.recibo.domain.Recibo;
import com.william.recibo.dto.requests.ReciboRequest;
import org.springframework.stereotype.Component;

@Component
public class ReciboMapper {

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
}
