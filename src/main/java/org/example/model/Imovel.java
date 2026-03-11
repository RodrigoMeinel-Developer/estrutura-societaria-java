package org.example.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Imovel {

    private BigDecimal valor;

    public Imovel (BigDecimal valor){
        this.valor = Objects.requireNonNull(valor, "Valor não pode ser nulo");
        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor do imóvel deve ser > 0");
        }
    }

    public BigDecimal getValor() {
        return valor;
    }
}
