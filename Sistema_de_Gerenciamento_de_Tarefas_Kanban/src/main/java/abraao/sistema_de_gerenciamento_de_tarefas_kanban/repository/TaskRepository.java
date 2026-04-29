package abraao.sistema_de_gerenciamento_de_tarefas_kanban.repository;

import abraao.sistema_de_gerenciamento_de_tarefas_kanban.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {
}
