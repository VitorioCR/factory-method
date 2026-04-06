package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoClasseExecutivaTest {

    @Test
    void deveIniciarAtendimentoClasseExecutiva() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("ClasseExecutiva");
        assertEquals("Atendimento na Classe Executiva iniciado. Fila prioritária.", atendimento.iniciarAtendimento());
    }

    @Test
    void deveFinalizarAtendimentoClasseExecutiva() {
        Atendimento atendimento = AtendimentoFactory.obterAtendimento("ClasseExecutiva");
        assertEquals("Check-in na Classe Executiva finalizado.", atendimento.finalizarAtendimento());
    }
}