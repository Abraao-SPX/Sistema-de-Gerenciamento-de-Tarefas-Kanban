package abraao.sistema_de_gerenciamento_de_tarefas_kanban.service;

import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.Task;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.TaskStatus;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.repository.TaskRepository;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.repository.TaskSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public Page<Task> getTasks(TaskStatus status, Long assigneeId, LocalDateTime startDate, LocalDateTime endDate, Pageable pageable) {
        Specification<Task> spec = Specification.where(TaskSpecification.hasStatus(status))
                .and(TaskSpecification.hasAssigneeId(assigneeId))
                .and(TaskSpecification.createdBetween(startDate, endDate));
        
        return taskRepository.findAll(spec, pageable);
    }
}
