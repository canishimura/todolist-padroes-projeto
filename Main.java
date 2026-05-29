package com.todo;

public class Main {

    public static void main(String[] args) {

        // Configura o serviço com os observers
        ServicoTarefa servico = new ServicoTarefa();
        servico.adicionarObserver(new NotificadorConsole());
        servico.adicionarObserver(new LogSistema());

        // ── Adicionando tarefas via Factory
        System.out.println("\n=== Adicionando Tarefas ===");
        Tarefa t1 = TarefaFactory.criar("ALTA",  "Estudar para a prova");
        Tarefa t2 = TarefaFactory.criar("MEDIA", "Fazer compras");
        Tarefa t3 = TarefaFactory.criar("BAIXA", "Organizar gaveta");

        servico.adicionarTarefa(t1);
        System.out.println();
        servico.adicionarTarefa(t2);
        System.out.println();
        servico.adicionarTarefa(t3);

        // Listando tarefas
        System.out.println("\n=== Tarefas Cadastradas ===");
        servico.listarTarefas();

        // Removendo uma tarefa
        System.out.println("\n=== Removendo Tarefa #" + t2.getId() + " ===");
        servico.removerTarefa(t2.getId());

        //Listagem final
        System.out.println("\n=== Tarefas Restantes ===");
        servico.listarTarefas();

        // Prova do Singleton
        System.out.println("\n=== Prova do Singleton ===");
        GerenciadorTarefas g1 = GerenciadorTarefas.getInstancia();
        GerenciadorTarefas g2 = GerenciadorTarefas.getInstancia();
        System.out.println("  g1 == g2 ? " + (g1 == g2)); // true
    }
}
