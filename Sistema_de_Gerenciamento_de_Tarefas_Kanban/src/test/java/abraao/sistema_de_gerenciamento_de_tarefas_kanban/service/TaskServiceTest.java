package abraao.sistema_de_gerenciamento_de_tarefas_kanban.service;

import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.Task;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.TaskStatus;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void getTasks_ShouldReturnPaginatedTasks() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Page<Task> mockPage = new PageImpl<>(Collections.singletonList(new Task()));
        
        when(taskRepository.findAll(any(Specification.class), eq(pageable))).thenReturn(mockPage);

        // Act
        Page<Task> result = taskService.getTasks(TaskStatus.DOING, 1L, null, null, pageable);

        // Assert
        assertEquals(1, result.getTotalElements());
        verify(taskRepository, times(1)).findAll(any(Specification.class), eq(pageable));
    }
}
