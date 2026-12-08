package Dia1.OrientaçãoaObjetosDesdeOPrimeiroPrograma;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaBancaria1 = new ContaBancaria(new BigDecimal("1010.00"));
        ContaBancaria contaBancaria2 = new ContaBancaria(new BigDecimal("10100.00"));
        ContaBancaria contaBancaria3 = new ContaBancaria(new BigDecimal("11.00"));

        contaBancaria1.depositar(BigDecimal.valueOf(10));
        contaBancaria1.sacar(BigDecimal.valueOf(20));
        contaBancaria1.imprimirSaldo();

        contaBancaria2.depositar(BigDecimal.valueOf(100));
        contaBancaria2.sacar(BigDecimal.valueOf(200));
        contaBancaria2.imprimirSaldo();

        contaBancaria3.depositar(BigDecimal.valueOf(1));
        contaBancaria3.sacar(BigDecimal.valueOf(2));
        contaBancaria3.imprimirSaldo();

        Produto produto1 = new Produto("postit", 100);
        Produto produto2 = new Produto("postit", 160);

        produto2.reservar(10);
        produto1 =  produto2;
        
        System.out.println("Qtd de estoque é: " + produto2.getEstoque());
        System.out.println("Qtd de estoque é: " + produto1.getEstoque());
    }
}