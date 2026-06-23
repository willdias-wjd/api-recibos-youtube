package com.william.recibo.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ValorPorExtenso {

    private static final String[] UNIDADES = {
            "", "um", "dois", "três", "quatro", "cinco", "seis", "sete", "oito", "nove",
            "dez", "onze", "doze", "treze", "quatorze", "quinze", "dezesseis", "dezessete", "dezoito", "dezenove"
    };

    private static final String[] DEZENAS = {
            "", "", "vinte", "trinta", "quarenta", "cinquenta", "sessenta", "setenta", "oitenta", "noventa"
    };

    private static final String[] CENTENAS = {
            "", "cento", "duzentos", "trezentos", "quatrocentos", "quinhentos", "seiscentos", "setententos", "oitocentos", "novecentos"
    };

    private static final String[][] GRUPOS = {
            {"", ""},
            {"mil", "mil"},
            {"milhão", "milhões"},
            {"bilhão", "bilhões"},
            {"trilhão", "trilhões"}
    };

    /**
     * Converte um valor BigDecimal em String por extenso (Moeda: Real).
     */
    public static String paraExtenso(BigDecimal valor) {
        if (valor == null) {
            return "zero reais";
        }

        // Garante duas casas decimais e arredonda se necessário
        BigDecimal valorFormatado = valor.setScale(2, RoundingMode.HALF_UP);

        long parteInteira = valorFormatado.longValue();
        int parteCentavos = valorFormatado.remainder(BigDecimal.ONE)
                .multiply(BigDecimal.valueOf(100))
                .intValue();

        if (parteInteira == 0 && parteCentavos == 0) {
            return "zero reais";
        }

        StringBuilder extenso = new StringBuilder();

        // 1. Processa a parte inteira (Reais)
        if (parteInteira > 0) {
            extenso.append(converterParteInteira(parteInteira));
            extenso.append(" ");
            extenso.append(parteInteira == 1 ? "real" : "reais");
        }

        // 2. Processa a parte decimal (Centavos)
        if (parteCentavos > 0) {
            if (extenso.length() > 0) {
                extenso.append(" e ");
            }
            extenso.append(converterCentenas(parteCentavos));
            extenso.append(" ");
            extenso.append(parteCentavos == 1 ? "centavo" : "centavos");
        }

        return extenso.toString().trim();
    }

    private static String converterParteInteira(long valor) {
        if (valor == 0) return "zero";

        StringBuilder resultado = new StringBuilder();
        int grupoPosicao = 0;

        while (valor > 0) {
            int bloco = (int) (valor % 1000);
            if (bloco > 0) {
                String extensoBloco = converterCentenas(bloco);
                String sufixoGrupo = (bloco == 1) ? GRUPOS[grupoPosicao][0] : GRUPOS[grupoPosicao][1];

                // Tratamento especial para "cem" vs "cento"
                if (bloco == 100) {
                    extensoBloco = "cem";
                }

                // Tratamento especial para "mil" (evita falar "um mil")
                if (grupoPosicao == 1 && bloco == 1) {
                    extensoBloco = "";
                }

                StringBuilder blocoAtual = new StringBuilder(extensoBloco);
                if (!sufixoGrupo.isEmpty()) {
                    if (!extensoBloco.isEmpty()) blocoAtual.append(" ");
                    blocoAtual.append(sufixoGrupo);
                }

                if (resultado.length() > 0) {
                    // Adiciona "e" se o bloco seguinte for menor que 100 ou múltiplo de 100
                    if (bloco < 100 || bloco % 100 == 0) {
                        resultado.insert(0, blocoAtual + " e ");
                    } else {
                        resultado.insert(0, blocoAtual + ", ");
                    }
                } else {
                    resultado.append(blocoAtual);
                }
            }
            valor /= 1000;
            grupoPosicao++;
        }

        return resultado.toString();
    }

    private static String converterCentenas(int numero) {
        int c = numero / 100;
        int d = (numero % 100) / 10;
        int u = numero % 10;

        StringBuilder buffer = new StringBuilder();

        if (c > 0) {
            buffer.append(CENTENAS[c]);
        }

        int restoDezena = numero % 100;

        if (restoDezena > 0) {
            if (buffer.length() > 0) {
                buffer.append(" e ");
            }

            if (restoDezena < 20) {
                buffer.append(UNIDADES[restoDezena]);
            } else {
                buffer.append(DEZENAS[d]);
                if (u > 0) {
                    buffer.append(" e ").append(UNIDADES[u]);
                }
            }
        }

        return buffer.toString();
    }
}
