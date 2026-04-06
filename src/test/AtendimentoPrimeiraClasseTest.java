package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoPrimeiraClasseTest {

    @Test
    void deveIniciarAtendimentoPrimeiraClasse() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("PrimeiraClasse");
        assertEquals("Atendimento na Primeira Classe iniciado. Atendimento exclusivo no lounge.", atendimento.iniciarAtendimento());
    }

    @Test
    void deveFinalizarAtendimentoPrimeiraClasse() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("PrimeiraClasse");
        assertEquals("Check-in na Primeira Classe finalizado.", atendimento.finalizarAtendimento());
    }
}