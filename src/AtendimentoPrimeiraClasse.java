package com.example.FactoryMethod;

public class AtendimentoPrimeiraClasse implements Atendimento {
    @Override
    public String iniciarAtendimento() {
        return "Atendimento na Primeira Classe iniciado. Atendimento exclusivo no lounge.";
    }

    @Override
    public String finalizarAtendimento() {
        return "Check-in na Primeira Classe finalizado.";
    }
}