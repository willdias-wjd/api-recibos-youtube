package com.william.recibo.mappers;

import com.william.recibo.domain.entities.Recebedor;
import com.william.recibo.dto.requests.RecebedorRequest;
import com.william.recibo.dto.responses.RecebedorResponse;
import org.springframework.stereotype.Component;

@Component
public class RecebedorMapper {

    public RecebedorResponse paraRecebedorResponse(Recebedor recebedor){
        return new RecebedorResponse(
                recebedor.getId(),
                recebedor.getNomeCompleto()
        );
    }

    public Recebedor paraRecebedorEntity(RecebedorRequest recebedorRequest){
        Recebedor recebedor = new Recebedor();
        recebedor.setNomeCompleto(recebedorRequest.nomeCompleto());
        recebedor.setCpf(recebedorRequest.cpf());
        recebedor.setRg(recebedorRequest.rg());
        return recebedor;
    }
}
