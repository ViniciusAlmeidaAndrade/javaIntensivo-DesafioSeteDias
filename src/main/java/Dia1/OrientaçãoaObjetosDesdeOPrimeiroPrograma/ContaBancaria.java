package Dia1.OrientaçãoaObjetosDesdeOPrimeiroPrograma;

import java.math.BigDecimal;

class ContaBancaria{
    private BigDecimal saldo;

    public ContaBancaria(BigDecimal saldo){
        validationContaBancaria(saldo);
        this.saldo = saldo;
    }

    public BigDecimal getSaldo(){
        return saldo;
    }

    public void imprimirSaldo(){
        System.out.println("Saldo atual: " + getSaldo());
    }

    private void validationContaBancaria(BigDecimal saldo){
        if(saldo == null){
            throw new IllegalArgumentException("Saldo não pode ser um valor nulo");
        }
        if (saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Saldo não pode ser um valor negativo");
        }
    }

    public void depositar(BigDecimal valor) {
        if(valor == null){
            throw new IllegalArgumentException("Deposito não pode ser um valor nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposite um valor maior que zero");
        }
        this.saldo = this.saldo.add(valor);
        System.out.println("Deposito efetuado com sucesso!");
    }

    public void sacar(BigDecimal valor) {
        if(valor == null){
            throw new IllegalArgumentException("Saque não pode ser um valor nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Saque um valor maior que zero");
        }
        if (valor.compareTo(saldo) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        this.saldo = this.saldo.subtract(valor);
        System.out.println("Saque efetuado com sucesso!");
    }
}
