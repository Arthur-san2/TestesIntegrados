package com.atividadeTestesIntegrados.service;

import com.atividadeTestesIntegrados.model.Task;
import com.atividadeTestesIntegrados.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void deveCriarTarefaComSucesso() {
        Task t = new Task("Título", "Descrição");
        Task saved = new Task("Título", "Descrição");
        saved.setId(1L);

        when(repository.save(any(Task.class))).thenReturn(saved);

        Task result = service.createTask(t);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repository, times(1)).save(any(Task.class));
    }

    @Test
    void deveLancarExcecaoAoCriarTarefaComTituloVazio() {
        Task t = new Task("", "Descrição");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.createTask(t));
        assertEquals("Title cannot be null or empty", ex.getMessage());
        verify(repository, never()).save(any());
    }
}