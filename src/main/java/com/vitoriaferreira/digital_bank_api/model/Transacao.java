package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

import javax.xml.crypto.Data;

public class Transacao {
    public Long id;
    public TipoTransacao tipoConta;
    public BigDecimal valorTransacao;
    public Data dataTransacao;

    public Conta contaOrigem;
    public Conta contaDestino;

    public Transacao(Long id, TipoTransacao tipoConta, BigDecimal valorTransacao, Data dataTransacao, Conta contaOrigem,
            Conta contaDestino) {
        this.id = id;
        this.tipoConta = tipoConta;
        this.valorTransacao = valorTransacao;
        this.dataTransacao = dataTransacao;
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    public Long getId() {
        return id;
    }

    public TipoTransacao getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(TipoTransacao tipoConta) {
        this.tipoConta = tipoConta;
    }

    public BigDecimal getValorTransacao() {
        return valorTransacao;
    }

    public void setValorTransacao(BigDecimal valorTransacao) {
        this.valorTransacao = valorTransacao;
    }

    public Data getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(Data dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(Conta contaOrigem) {
        this.contaOrigem = contaOrigem;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) {
        this.contaDestino = contaDestino;
    }

}
