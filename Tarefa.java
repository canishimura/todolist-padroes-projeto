package com.todo;

// Modelo simples de uma tarefa
public class Tarefa {
    private static int contador = 1;

    private final int id;
    private String titulo;
    private String prioridade; // "ALTA", "MEDIA", "BAIXA"

    public Tarefa(String titulo, String prioridade) {
        this.id = contador++;
        this.titulo = titulo;
        this.prioridade = prioridade;
    }

    public int getId()           { return id; }
    public String getTitulo()    { return titulo; }
    public String getPrioridade(){ return prioridade; }

    @Override
    public String toString() {
        return "[#" + id + "] " + titulo + " (Prioridade: " + prioridade + ")";
    }
}
