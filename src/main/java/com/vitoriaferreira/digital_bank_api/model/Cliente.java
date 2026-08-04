package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

public class Cliente {
    public Long id;
    public String nome;
    public BigDecimal cpf;

    public Cliente(Long id, String nome, BigDecimal cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getCpf() {
        return cpf;
    }

    public void setCpf(BigDecimal cpf) {
        this.cpf = cpf;
    }
}
