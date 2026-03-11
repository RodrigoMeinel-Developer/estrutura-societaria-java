package org.example.service;

import org.example.model.Empresa;
import org.example.model.Imovel;
import org.example.model.PessoaFisica;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalcularPatrimonioTest {

    @Test
    void deveSomarBensDaEmpresaESociosDiretosEIndiretos() {
        // Pessoas
        PessoaFisica rodrigo = new PessoaFisica("50262870002",
                List.of(new Imovel(new BigDecimal("50"))));

        PessoaFisica tafany = new PessoaFisica("68355428021",
                List.of(new Imovel(new BigDecimal("30"))));

        PessoaFisica luiza = new PessoaFisica("18477408041",
                List.of(new Imovel(new BigDecimal("50"))));

        // Global (200) + Luiza (50) = 250
        Empresa global = new Empresa("69552883000149",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(luiza));

        // AutoCar (200) + Rodrigo (50) + Tafany (30) + Global (200) + Luiza (50) = 530
        Empresa autoCar = new Empresa("83100280000137",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(rodrigo, tafany, global));

        CalculadoraPatrimonio calc = new CalculadoraPatrimonio();
        BigDecimal total = calc.calcular(autoCar);

        assertEquals(0, total.compareTo(new BigDecimal("530")));
    }

    @Test
    void naoDeveContabilizarMesmoSocioDuasVezesQuandoApareceEmDoisCaminhos() {
        // Rodrigo aparece em AutoCar e também dentro da Global.
        PessoaFisica rodrigo = new PessoaFisica("50262870002",
                List.of(new Imovel(new BigDecimal("50"))));

        PessoaFisica luiza = new PessoaFisica("18477408041",
                List.of(new Imovel(new BigDecimal("50"))));

        Empresa global = new Empresa("69552883000149",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(luiza, rodrigo)); // Rodrigo repetido

        Empresa autoCar = new Empresa("83100280000137",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(rodrigo, global)); // Rodrigo aparece aqui também

        // Se contasse Rodrigo 2x, daria 200 + 50 + 200 + 50 + 50 = 550
        // Mas o correto é contar Rodrigo apenas uma vez: 200 + 50 + 200 + 50 = 500
        CalculadoraPatrimonio calc = new CalculadoraPatrimonio();
        BigDecimal total = calc.calcular(autoCar);

        assertEquals(0, total.compareTo(new BigDecimal("500")));
    }

    @Test
    void naoDeveEntrarEmLoopQuandoHaCicloEntreEmpresas() {
        PessoaFisica rodrigo = new PessoaFisica("50262870002",
                List.of(new Imovel(new BigDecimal("50"))));

        Empresa a = new Empresa("11111111000111",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(rodrigo));

        Empresa b = new Empresa("22222222000122",
                List.of(new Imovel(new BigDecimal("300"))),
                List.of(a));

        // cria ciclo: A -> B e B -> A
        a.adicionarSocio(b);;

        // Total esperado ao calcular A:
        // A (200) + Rodrigo (50) + B (300) = 550
        // (A não pode ser contado de novo ao voltar no ciclo)
        CalculadoraPatrimonio calc = new CalculadoraPatrimonio();
        BigDecimal total = calc.calcular(a);

        assertEquals(0, total.compareTo(new BigDecimal("550")));
    }

    @Test
    void naoDeveEntrarEmLoopQuandoEmpresaEhSocioDelaMesma() {
        PessoaFisica luiza = new PessoaFisica("18477408041",
                List.of(new Imovel(new BigDecimal("50"))));

        Empresa a = new Empresa("11111111000111",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(luiza));

        // A é sócia dela mesma
        a.adicionarSocio(a);

        // Total: A (200) + Luiza (50) = 250
        // (A não pode ser somada novamente)
        CalculadoraPatrimonio calc = new CalculadoraPatrimonio();
        BigDecimal total = calc.calcular(a);

        assertEquals(0, total.compareTo(new BigDecimal("250")));
    }
}