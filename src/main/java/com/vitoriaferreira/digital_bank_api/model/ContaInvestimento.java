package com.vitoriaferreira.digital_bank_api.model;

import java.math.BigDecimal;

public class ContaInvestimento {
    public String perfil;

    public ContaInvestimento(String perfil) {
        this.perfil = perfil;
    }

    public void sacar(BigDecimal valor) {
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

}
