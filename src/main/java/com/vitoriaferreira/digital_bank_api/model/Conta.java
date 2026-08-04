package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

public class Conta {
    public Long id;
    public int numeroConta;
    public BigDecimal saldoConta;

    public Conta(Long id, int numeroConta, BigDecimal saldoConta) {
        this.id = id;
        this.numeroConta = numeroConta;
        this.saldoConta = saldoConta;
    }

    // Saldo so deve mudar por esses dois metodos.
    public void depositas(BigDecimal valor) {
    };

    public void sacar(BigDecimal valor) {
    }

    public Long getId() {
        return id;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public BigDecimal getSaldoConta() {
        return saldoConta;
    }

}
