package com.atividadeTestesIntegrados.controller;

import com.atividadeTestesIntegrados.model.Task;
import com.atividadeTestesIntegrados.repository.TaskRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void postApiTasks_deveCriarTarefaERetornar200EJson() throws Exception {
        Task t = new Task("Comprar leite", "Ir ao mercado");
        String json = objectMapper.writeValueAsString(t);

        mockMvc.perform(post("/api/tasks/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.title", is("Comprar leite")))
                .andExpect(jsonPath("$.completed", is(false)));
    }

    @Test
    void getApiTasks_deveRetornarListaComTarefaCriada() throws Exception {
        @SuppressWarnings("unused")
        Task saved = repository.save(new Task("Tarefa X", "descrição"));

        mockMvc.perform(get("/api/tasks/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("Tarefa X")));
    }
}
