package org.example;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String tipoCliente, double saldoInicial) {
        super("Poupança", tipoCliente, saldoInicial);
    }

    @Override
    public void calculaValorTarifaManutencao() {
        System.out.println("Tarifa de Conta Poupança: Isento.");
    }
}