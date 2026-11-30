package aula6junit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Testes de Lista de Tarefas")
class TaskListTest {

    private List<Task> tasks;

    @BeforeEach
    void setUp() {
        tasks = new ArrayList<>();
    }

    @Test
    @DisplayName("Deve adicionar tarefas e validar título não vazio")
    void testAddTask() {
        Task task = new Task("Estudar JUnit 5");
        tasks.add(task);

        assertAll("Criação e adição",
            () -> assertEquals(1, tasks.size()),
            () -> assertEquals("Estudar JUnit 5", tasks.get(0).getTitle()),
            () -> assertFalse(tasks.get(0).isCompleted()),
            () -> assertThrows(IllegalArgumentException.class, () -> new Task("   "))
        );
    }

    @Test
    @DisplayName("Deve marcar tarefa como concluída e voltar para pendente")
    void testCompleteTask() {
        Task task = new Task("Fazer exercícios da aula 6.1");
        tasks.add(task);

        task.markAsCompleted();
        assertTrue(task.isCompleted());

        task.markAsPending();
        assertFalse(task.isCompleted());
    }

    @Test
    @DisplayName("Deve remover tarefa da lista")
    void testRemoveTask() {
        Task task1 = new Task("Tarefa 1");
        Task task2 = new Task("Tarefa 2");
        tasks.add(task1);
        tasks.add(task2);

        tasks.remove(task1);

        assertEquals(1, tasks.size());
        assertEquals("Tarefa 2", tasks.get(0).getTitle());
    }
}