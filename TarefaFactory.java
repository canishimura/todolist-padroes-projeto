package com.todo;

/**
 * PADRÃO 2: FACTORY METHOD
 *
 * Centraliza a criação de tarefas. O cliente não precisa saber
 * como uma Tarefa é construída — basta informar o tipo.
 */
public class TarefaFactory {

    public static Tarefa criar(String tipo, String titulo) {
        return switch (tipo.toUpperCase()) {
            case "ALTA"  -> new Tarefa(titulo, "ALTA");
            case "MEDIA" -> new Tarefa(titulo, "MEDIA");
            case "BAIXA" -> new Tarefa(titulo, "BAIXA");
            default -> throw new IllegalArgumentException("Tipo inválido: " + tipo);
        };
    }
}
