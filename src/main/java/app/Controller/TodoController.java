package app.Controller;

import app.Dto.PatchTodoRequest;
import app.Dto.TodoRequest;
import app.Dto.UpdateTodoRequest;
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

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable long id, @RequestBody UpdateTodoRequest request){
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found with this id: " + id));
        todo.setText(request.text());
        todo.setCompleted(request.completed());
        return  todoRepository.save(todo);
    }

    @PatchMapping("/{id}")
    public Todo patchTodo(@PathVariable long id, @RequestBody PatchTodoRequest request){
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found with this id: " + id));
        todo.setCompleted(request.completed());
        return todoRepository.save(todo);
    }
}
