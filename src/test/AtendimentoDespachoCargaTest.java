package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtendimentoDespachoCargaTest {

    @Test
    void deveProcessarCarga() {
        AtendimentoDespachoCarga carga = new AtendimentoDespachoCarga();
        assertEquals("Iniciando processamento de carga aérea.", carga.processarCarga());
    }

    @Test
    void deveConcluirCarga() {
        AtendimentoDespachoCarga carga = new AtendimentoDespachoCarga();
        assertEquals("Carga processada e enviada para o avião.", carga.concluirCarga());
    }
}