package com.example.FactoryMethod;

public class AtendimentoFactory {
    public static Atendimento obterAtendimento(String tipo) {
        Class classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("com.example.FactoryMethod.Atendimento" + tipo);
            // Tenta criar uma nova instância da classe carregada
            objeto = classe.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Tipo de atendimento inexistente");
        }
        
        if (!(objeto instanceof Atendimento)) {
            throw new IllegalArgumentException("Tipo de atendimento inválido");
        }
        
        return (Atendimento) objeto;
    }
}