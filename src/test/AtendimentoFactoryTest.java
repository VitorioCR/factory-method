package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoFactoryTest {

    @Test
    void deveRetornarExcecaoParaTipoAtendimentoInexistente() {
        try {
            Atendimento atendimento = AtendimentoFactory.obterAtendimento("Vip");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tipo de atendimento inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaTipoAtendimentoInvalido() {
        try {
            Atendimento atendimento = AtendimentoFactory.obterAtendimento("DespachoCarga");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tipo de atendimento inválido", e.getMessage());
        }
    }
}