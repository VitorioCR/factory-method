package com.example.FactoryMethod;

public class AtendimentoClasseEconomica implements Atendimento {
    @Override
    public String iniciarAtendimento() {
        return "Atendimento na Classe Econômica iniciado. Filas padrão.";
    }

    @Override
    public String finalizarAtendimento() {
        return "Check-in na Classe Econômica finalizado.";
    }
}