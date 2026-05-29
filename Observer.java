package com.todo;

// Interface do Observer
interface TarefaObserver {
    void aoAdicionarTarefa(Tarefa t);
}

// Observer concreto: exibe notificação no console
class NotificadorConsole implements TarefaObserver {
    @Override
    public void aoAdicionarTarefa(Tarefa t) {
        System.out.println("  [Notificação] Nova tarefa adicionada: \"" + t.getTitulo() + "\"");
    }
}

// Observer concreto: registra log
class LogSistema implements TarefaObserver {
    @Override
    public void aoAdicionarTarefa(Tarefa t) {
        System.out.println("  [Log] Evento registrado para tarefa #" + t.getId());
    }
}

// Subject (quem dispara os eventos)
class ServicoTarefa {
    private final java.util.List<TarefaObserver> observers = new java.util.ArrayList<>();
    private final GerenciadorTarefas repositorio = GerenciadorTarefas.getInstancia();

    public void adicionarObserver(TarefaObserver o) {
        observers.add(o);
    }

    public void adicionarTarefa(Tarefa t) {
        repositorio.adicionar(t);
        observers.forEach(o -> o.aoAdicionarTarefa(t));
    }

    public void removerTarefa(int id) {
        boolean ok = repositorio.remover(id);
        System.out.println("  [Repositório] Remoção da tarefa #" + id + ": " + (ok ? "OK" : "não encontrada"));
    }

    public void listarTarefas() {
        var lista = repositorio.listar();
        if (lista.isEmpty()) {
            System.out.println("  (nenhuma tarefa)");
        } else {
            lista.forEach(t -> System.out.println("  " + t));
        }
    }
}
