package abraao.sistema_de_gerenciamento_de_tarefas_kanban.controller;

import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.Task;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.TaskStatus;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<Page<Task>> listTasks(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) Long assigneeId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            Pageable pageable) {
        
        Page<Task> tasks = taskService.getTasks(status, assigneeId, startDate, endDate, pageable);
        return ResponseEntity.ok(tasks);
    }
}
