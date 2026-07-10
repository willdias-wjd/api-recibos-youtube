package com.william.recibo.services.implementations;

import com.william.recibo.domain.entities.Pagador;
import com.william.recibo.dto.requests.PagadorRequest;
import com.william.recibo.mappers.PagadorMapper;
import com.william.recibo.repositories.PagadorRepository;
import com.william.recibo.services.PagadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PagadorServiceImpl implements PagadorService {

    @Autowired
    private PagadorRepository pagadorRepository;

    @Autowired
    private PagadorMapper pagadorMapper;

    @Override
    public Pagador obterOuCriarPagador(PagadorRequest request) {
        // RECUPERAR DADOS DO PAGADOR
        Optional<Pagador> pagador = pagadorRepository.findByCpf(request.cpf());

        if(pagador.isEmpty()){
            pagador = Optional.of(pagadorRepository.save(pagadorMapper.paraPagadorEntity(request)));
        }

        return pagador.get();
    }
}
