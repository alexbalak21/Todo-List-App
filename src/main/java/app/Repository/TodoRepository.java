package app.Repository;

import app.Model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Spring generates the SQL automatically based on the method name:
    List<Todo> findByCompleted(boolean completed);

    List<Todo> findByTextContainingIgnoreCase(String keyword);
}
