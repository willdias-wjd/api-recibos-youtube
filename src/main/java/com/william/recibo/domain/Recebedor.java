package com.william.recibo.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "TB_RECEBEDOR")
public class Recebedor extends Pessoa{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
