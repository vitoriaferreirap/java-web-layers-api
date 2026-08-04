package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {
    public BigDecimal taxa;

    public ContaPoupanca(Long id, int numeroConta, BigDecimal saldoConta, BigDecimal taxa) {
        super(id, numeroConta, saldoConta);
        this.taxa = taxa;
    }

    public void sacar(BigDecimal valor) {
    }

    public BigDecimal getTaxa() {
        return taxa;
    }

    public void setTaxa(BigDecimal taxa) {
        this.taxa = taxa;
    }

}
