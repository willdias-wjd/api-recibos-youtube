package com.william.recibo.services.implementations;

import com.william.recibo.domain.entities.Recebedor;
import com.william.recibo.dto.requests.RecebedorRequest;
import com.william.recibo.mappers.RecebedorMapper;
import com.william.recibo.repositories.RecebedorRepository;
import com.william.recibo.services.RecebedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RecebedorServiceImpl implements RecebedorService {

    @Autowired
    private RecebedorRepository recebedorRepository;

    @Autowired
    private RecebedorMapper recebedorMapper;

    @Override
    public Recebedor obterOuCriarRecebedor(RecebedorRequest request) {
        // RECUPERAR DADOS DO RECEBEDOR
        Optional<Recebedor> recebedor = recebedorRepository.findByCpf(request.cpf());

        if(recebedor.isEmpty()){
            recebedor = Optional.of(recebedorRepository.save(recebedorMapper.paraRecebedorEntity(request)));
        }

        return recebedor.get();
    }
}
