package com.william.recibo.services.implementations;

import com.william.recibo.domain.entities.Pagador;
import com.william.recibo.domain.entities.Recebedor;
import com.william.recibo.domain.entities.Recibo;
import com.william.recibo.domain.exceptions.ReciboDuplicadoException;
import com.william.recibo.domain.exceptions.RecursoNaoEncontrado;
import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;
import com.william.recibo.mappers.ReciboMapper;
import com.william.recibo.repositories.ReciboRepository;
import com.william.recibo.services.PagadorService;
import com.william.recibo.services.RecebedorService;
import com.william.recibo.services.ReciboService;
import com.william.recibo.utils.ValorPorExtenso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReciboServiceImpl implements ReciboService {
    @Autowired
    private ReciboRepository reciboRepository;

    @Autowired
    private ReciboMapper reciboMapper;

    @Autowired
    private PagadorService pagadorService;

    @Autowired
    private RecebedorService recebedorService;

    @Override
    public ReciboResponse gerarRecibo(ReciboRequest request) {
        Pagador pagador = pagadorService.obterOuCriarPagador(request.pagador());

        Recebedor recebedor = recebedorService.obterOuCriarRecebedor(request.recebedor());

        if(reciboRepository.existsByNumeroReciboAndPagadorId(request.numeroRecibo(), pagador.getId())){
            throw new ReciboDuplicadoException("Recibo com número "+ request.numeroRecibo()
                    +" já existe para o pagador "+ pagador.getNomeCompleto());
        }

        String valorPorExtenso = ValorPorExtenso.paraExtenso(request.valor());

        Recibo recibo = reciboMapper.paraReciboEntity(request, valorPorExtenso, pagador, recebedor);

        Recibo reciboSalvo = reciboRepository.save(recibo);

        return reciboMapper.paraReciboResponse(reciboSalvo);
    }

    @Override
    public List<ReciboResponse> listarRecibos() {
        List<Recibo> recibos =  reciboRepository.findAll();
        return recibos.stream().map(reciboMapper::paraReciboResponse).toList();
    }

    @Override
    public ReciboResponse buscarReciboPorId(long id) {
        Recibo recibo = reciboRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Recibo não encontrado com id: " + id));
        return reciboMapper.paraReciboResponse(recibo);
    }

    @Override
    public void excluirRecibo(long id) {
        buscarReciboPorId(id);
        reciboRepository.deleteById(id);
    }
}
