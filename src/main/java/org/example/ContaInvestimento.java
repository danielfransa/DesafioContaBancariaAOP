package org.example;

public class ContaInvestimento extends Conta {

    public ContaInvestimento(String tipoCliente, double saldoInicial) {
        super("Investimento", tipoCliente, saldoInicial);
    }

    @Override
    public void calculaValorTarifaManutencao() {
        System.out.println("Tarifa de Conta Investimento: R$ 15,00 mensais.");
    }
}
