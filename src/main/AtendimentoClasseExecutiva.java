package com.example.FactoryMethod;

public class AtendimentoClasseExecutiva implements Atendimento {
    @Override
    public String iniciarAtendimento() {
        return "Atendimento na Classe Executiva iniciado. Fila prioritária.";
    }

    @Override
    public String finalizarAtendimento() {
        return "Check-in na Classe Executiva finalizado.";
    }
}