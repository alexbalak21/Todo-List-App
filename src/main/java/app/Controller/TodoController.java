package app.Controller;

import app.Dto.TodoRequest;
import app.Model.Todo;
import app.Repository.TodoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public List<Todo> getAll(){
        return todoRepository.findAll();
    }

    @PostMapping
    public Todo postTodo(@RequestBody TodoRequest request){
        Todo todo = new Todo(request.text());
        return todoRepository.save(todo);

    }

}
