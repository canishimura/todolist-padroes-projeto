package com.todo;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    private static GerenciadorTarefas instancia;
    private final List<Tarefa> tarefas = new ArrayList<>();

    private GerenciadorTarefas() {}

    public static GerenciadorTarefas getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorTarefas();
        }
        return instancia;
    }

    public void adicionar(Tarefa t) {
        tarefas.add(t);
        System.out.println("  [Repositório] Tarefa salva: " + t);
    }

    public List<Tarefa> listar() {
        return tarefas;
    }

    public boolean remover(int id) {
        return tarefas.removeIf(t -> t.getId() == id);
    }
}
