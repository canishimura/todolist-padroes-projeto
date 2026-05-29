# 📝 ToDo List — Padrões de Projeto em Java

## Tema
Aplicativo de Tarefas simples, onde o usuário pode adicionar, listar e remover tarefas com diferentes prioridades.

---

## Arquitetura Geral

```
src/com/todo/
├── Tarefa.java            ← Modelo de dados
├── GerenciadorTarefas.java ← Padrão Singleton
├── TarefaFactory.java     ← Padrão Factory Method
├── Observer.java          ← Padrão Observer
└── Main.java              ← Ponto de entrada
```

**Fluxo:** `Main` cria tarefas via `TarefaFactory` → entrega ao `ServicoTarefa` → que salva no `GerenciadorTarefas` (Singleton) e notifica os `Observers`.

---

## Padrões Aplicados

### 1. Singleton — `GerenciadorTarefas`

**Onde:** `GerenciadorTarefas.java`

**Como:** Construtor privado e método estático `getInstancia()` garantem que só existe uma lista de tarefas durante toda a execução:

```java
public static GerenciadorTarefas getInstancia() {
    if (instancia == null) {
        instancia = new GerenciadorTarefas();
    }
    return instancia;
}
```

**Por quê:** Evita que duas partes do sistema criem listas separadas de tarefas, gerando inconsistência. Simula um repositório/banco de dados compartilhado.

**Prova:** `g1 == g2 ? true` — ambas as referências apontam para o mesmo objeto.

---

### 2. Factory Method — `TarefaFactory`

**Onde:** `TarefaFactory.java`

**Como:** Método estático centraliza a criação de tarefas. O cliente informa apenas o tipo e o título:

```java
Tarefa t = TarefaFactory.criar("ALTA", "Estudar para a prova");
```

**Por quê:** Se a construção de `Tarefa` mudar (ex: validações, novos campos), só a Factory é alterada. O restante do código não precisa saber como uma Tarefa é criada.

---

### 3. Observer — `TarefaObserver` / `ServicoTarefa`

**Onde:** `Observer.java`

**Como:** `ServicoTarefa` (Subject) mantém uma lista de observers. Ao adicionar uma tarefa, notifica todos automaticamente:

```java
// Registra observers
servico.adicionarObserver(new NotificadorConsole());
servico.adicionarObserver(new LogSistema());

// Ao adicionar, todos são notificados
servico.adicionarTarefa(tarefa);
```

**Por quê:** Desacopla a lógica de negócio (salvar tarefa) dos efeitos colaterais (exibir notificação, gravar log). Novos observers podem ser adicionados sem alterar `ServicoTarefa`.

---

## Diagrama de Classes (UML)

```
        Main
          |
          | usa
          v
   TarefaFactory ──cria──> Tarefa
                              |
                              | salvo em
                              v
   ServicoTarefa ──────> GerenciadorTarefas  (Singleton)
        |
        | notifica
        v
  <<interface>>
  TarefaObserver
     /       \
NotificadorConsole   LogSistema
```

---

## Como Executar

```bash
# Compilar
javac -d out $(find src -name "*.java")

# Executar
java -cp out com.todo.Main
```

**Saída esperada:**
```
=== Adicionando Tarefas ===
  [Repositório] Tarefa salva: [#1] Estudar para a prova (Prioridade: ALTA)
  [Notificação] Nova tarefa adicionada: "Estudar para a prova"
  [Log] Evento registrado para tarefa #1
  ...

=== Prova do Singleton ===
  g1 == g2 ? true
```

---

## Considerações Finais

| Padrão | Classe | Benefício |
|---|---|---|
| Singleton | `GerenciadorTarefas` | Um único repositório compartilhado |
| Factory Method | `TarefaFactory` | Criação centralizada e desacoplada |
| Observer | `ServicoTarefa` + observers | Notificações sem acoplamento |

Os três padrões trabalham juntos: a `Factory` cria, o `Singleton` armazena, e o `Observer` reage — cada um com responsabilidade bem definida.
