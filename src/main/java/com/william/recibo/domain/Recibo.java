package com.william.recibo.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "TB_RECIBOS")
public class Recibo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private String valorPorExtenso;

    @Column(nullable = false)
    private Integer numeroRecibo;

    @Column(nullable = false)
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "pagador_id")
    private Pagador pagador;

    @ManyToOne
    @JoinColumn(name = "recebedor_id")
    private Recebedor recebedor;
}
