package org.example.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PessoaFisica implements Socio {

     private String cpf;
     private List<Imovel> imoveis;

     public PessoaFisica(String cpf, List<Imovel> imoveis){
         if (cpf ==null || cpf.isBlank()){
             throw new IllegalArgumentException("CPF é Obrigatório");
         }
         this.cpf = cpf;
         this.imoveis = new ArrayList<>(imoveis);
     }



     @Override
     public String getDocumento(){
         return cpf;
     }

     @Override
    public BigDecimal getTotalBensImoveis(){
         return imoveis.stream()
                 .map(Imovel::getValor)
                 .reduce(BigDecimal.ZERO, BigDecimal::add);
     }
}
