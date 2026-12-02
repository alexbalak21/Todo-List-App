package app.Controller;

import app.Model.Todo;
import app.Repository.TodoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    @GetMapping("api/todos/")
    public List<Todo> getAll(){
        return todoRepository.findAll();
    }

}
