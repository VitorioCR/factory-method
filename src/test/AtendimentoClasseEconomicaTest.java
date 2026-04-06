package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoClasseEconomicaTest {

    @Test
    void deveIniciarAtendimentoClasseEconomica() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("ClasseEconomica");
        assertEquals("Atendimento na Classe Econômica iniciado. Filas padrão.", atendimento.iniciarAtendimento());
    }

    @Test
    void deveFinalizarAtendimentoClasseEconomica() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("ClasseEconomica");
        assertEquals("Check-in na Classe Econômica finalizado.", atendimento.finalizarAtendimento());
    }
}