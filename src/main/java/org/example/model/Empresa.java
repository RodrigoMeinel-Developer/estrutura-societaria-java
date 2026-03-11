package org.example.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Empresa implements Socio {

    private final String cnpj;
    private final List<Imovel> imoveis;
    private final List<Socio> socios;


    public Empresa (String cnpj, List<Imovel> imoveis, List<Socio>socios) {
        if (cnpj == null || cnpj.isBlank()) {
            throw new IllegalArgumentException("CNPJ é Obrigatório");
        }
        this.cnpj = cnpj;
        this.imoveis  = new ArrayList<>(imoveis);
        this.socios = new ArrayList<>(socios);
    }

    @Override
    public String getDocumento() {
        return cnpj;
    }

    public List<Socio> getSocios() {
        return socios;
    }

    public void adicionarSocio(Socio socio) {
        this.socios.add(Objects.requireNonNull(socio, "Sócio não pode ser nulo"));
    }

    @Override
    public BigDecimal getTotalBensImoveis() {
        return imoveis.stream()
                .map(Imovel::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}