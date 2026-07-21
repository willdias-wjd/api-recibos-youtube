package com.william.recibo.controllers;

import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;
import com.william.recibo.services.ReciboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recibos")
public class ReciboController {

    @Autowired
    private ReciboService reciboService;

    @PostMapping
    public ResponseEntity<ReciboResponse> salvarRecibo(@RequestBody ReciboRequest reciboRequest){
        ReciboResponse recibo = reciboService.gerarRecibo(reciboRequest);
        return ResponseEntity.ok(recibo);
    }

    @GetMapping
    public ResponseEntity<List<ReciboResponse>> listarRecibos(){
        List<ReciboResponse> recibos = reciboService.listarRecibos();
        return ResponseEntity.ok(recibos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReciboResponse> buscarReciboPorId(@PathVariable long id){
        ReciboResponse recibo = reciboService.buscarReciboPorId(id);
        return ResponseEntity.ok(recibo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirRecibo(@PathVariable long id){
        reciboService.excluirRecibo(id);
        return ResponseEntity.noContent().build();
    }
}
