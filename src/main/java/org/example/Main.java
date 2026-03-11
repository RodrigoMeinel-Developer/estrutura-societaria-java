package org.example;

import org.example.model.Empresa;
import org.example.model.Imovel;
import org.example.model.PessoaFisica;
import org.example.service.CalculadoraPatrimonio;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Pessoas
        PessoaFisica rodrigo = new PessoaFisica(
                "50262870002",
                List.of(new Imovel(new BigDecimal("50")))
        );

        PessoaFisica tafany = new PessoaFisica(
                "68355428021",
                List.of(new Imovel(new BigDecimal("30")))
        );

        PessoaFisica luiza = new PessoaFisica(
                "18477408041",
                List.of(new Imovel(new BigDecimal("50")))
        );

        // Empresa Global (tem Luiza como sócio)
        Empresa global = new Empresa(
                "69552883000149",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(luiza)
        );

        // Empresa AutoCar (tem Global como sócio)
        Empresa autoCar = new Empresa(
                "83100280000137",
                List.of(new Imovel(new BigDecimal("200"))),
                List.of(rodrigo, tafany, global)
        );

        // Calcula
        CalculadoraPatrimonio calc = new CalculadoraPatrimonio();
        BigDecimal totalaltoCar = calc.calcular(autoCar);
        BigDecimal totalglobal = calc.calcular (global);

        System.out.println("Total Empresa AutoCar = " + totalaltoCar);
        System.out.println("Total Empresa Global = " + totalglobal);
    }
}