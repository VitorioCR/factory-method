package com.example.FactoryMethod;

public class AtendimentoDespachoCarga {
    public String processarCarga() {
        return "Iniciando processamento de carga aérea.";
    }

    public String concluirCarga() {
        return "Carga processada e enviada para o avião.";
    }
}