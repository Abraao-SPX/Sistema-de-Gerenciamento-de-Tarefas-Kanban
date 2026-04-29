package abraao.sistema_de_gerenciamento_de_tarefas_kanban.repository;

import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.Task;
import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.TaskStatus;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDateTime;

public class TaskSpecification {

    public static Specification<Task> hasStatus(TaskStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Task> hasAssigneeId(Long assigneeId) {
        return (root, query, criteriaBuilder) ->
                assigneeId == null ? null : criteriaBuilder.equal(root.get("assignee").get("id"), assigneeId);
    }

    public static Specification<Task> createdBetween(LocalDateTime start, LocalDateTime end) {
        return (root, query, criteriaBuilder) -> {
            if (start == null && end == null) return null;
            if (start != null && end != null) return criteriaBuilder.between(root.get("createdAt"), start, end);
            if (start != null) return criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), start);
            return criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), end);
        };
    }
}
