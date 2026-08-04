package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {
    public BigDecimal limiteChequeEspecial;

    public ContaCorrente(Long id, int numeroConta, BigDecimal saldoConta, BigDecimal limiteChequeEspecial) {
        super(id, numeroConta, saldoConta);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public void sacar(BigDecimal valor) {
    }

    public BigDecimal getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(BigDecimal limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

}
