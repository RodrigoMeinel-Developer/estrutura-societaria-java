package org.example.service;

import org.example.model.Empresa;
import org.example.model.Socio;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class CalculadoraPatrimonio {

    public BigDecimal calcular(Empresa empresa) {
        Set<String> visitados = new HashSet<>();
        return calcularRecursivo(empresa, visitados);
    }

    private BigDecimal calcularRecursivo(Socio socio, Set<String> visitados) {

        // Se já foi visitado, não soma novamente
        if (visitados.contains(socio.getDocumento())) {
            return BigDecimal.ZERO;
        }

        // Marca como visitado
        visitados.add(socio.getDocumento());

        // Soma os bens próprios
        BigDecimal total = socio.getTotalBensImoveis();

        // Se for empresa, percorre os sócios dela
        if (socio instanceof Empresa empresa) {
            for (Socio s : empresa.getSocios()) {
                total = total.add(calcularRecursivo(s, visitados));
            }
        }

        return total;
    }
}