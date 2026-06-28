package com.william.recibo.services.implementations;

import com.william.recibo.domain.Pagador;
import com.william.recibo.domain.Recebedor;
import com.william.recibo.domain.Recibo;
import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;
import com.william.recibo.mappers.PagadorMapper;
import com.william.recibo.mappers.RecebedorMapper;
import com.william.recibo.mappers.ReciboMapper;
import com.william.recibo.repositories.PagadorRepository;
import com.william.recibo.repositories.RecebedorRepository;
import com.william.recibo.repositories.ReciboRepository;
import com.william.recibo.services.ReciboService;
import com.william.recibo.utils.ValorPorExtenso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReciboServiceImpl implements ReciboService {

    @Autowired
    private PagadorRepository pagadorRepository;

    @Autowired
    private RecebedorRepository recebedorRepository;

    @Autowired
    private ReciboRepository reciboRepository;

    @Autowired
    private ReciboMapper reciboMapper;

    @Autowired
    private PagadorMapper pagadorMapper;

    @Autowired
    private RecebedorMapper recebedorMapper;


    @Override
    public ReciboResponse gerarRecibo(ReciboRequest request) {
        // RECUPERAR DADOS DO PAGADOR
        Optional<Pagador> pagador = pagadorRepository.findByCpf(request.pagador().cpf());

        if(pagador.isEmpty()){
            pagador = Optional.of(pagadorRepository.save(pagadorMapper.paraPagadorEntity(request.pagador())));
        }

        // RECUPERAR DADOS DO RECEBEDOR
        Optional<Recebedor> recebedor = recebedorRepository.findByCpf(request.recebedor().cpf());

        if(recebedor.isEmpty()){
            recebedor = Optional.of(recebedorRepository.save(recebedorMapper.paraRecebedorEntity(request.recebedor())));
        }

        // CONVERTER O VALOR PARA EXTENSO
        String valorPorExtenso = ValorPorExtenso.paraExtenso(request.valor());

        // CRIAR O RECIBO ASSOCIANDO O PAGADOR E RECEBEDOR, E SALVAR NO BANCO DE DADOS
        Recibo recibo = reciboMapper.paraReciboEntity(request, valorPorExtenso, pagador.get(), recebedor.get());

        Recibo reciboSalvo = reciboRepository.save(recibo);

        return reciboMapper.paraReciboResponse(reciboSalvo);
    }
}
