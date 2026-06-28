package com.william.recibo.controllers;

import com.william.recibo.dto.requests.ReciboRequest;
import com.william.recibo.dto.responses.ReciboResponse;
import com.william.recibo.services.ReciboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
