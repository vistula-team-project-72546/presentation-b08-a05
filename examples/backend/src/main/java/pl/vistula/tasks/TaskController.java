package pl.vistula.tasks;
import java.net.URI;
import java.util.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.vistula.tasks.Models.*;
@RestController
@RequestMapping("/api")
public class TaskController {
 private final TaskRepository repository;private final TaskService service;
 public TaskController(TaskRepository repository,TaskService service){this.repository=repository;this.service=service;}
 @GetMapping("/info") public Map<String,Object> info(){return Map.of("applicationName","Vistula SQL Task Manager","version","1.0.0","studentIds",List.of("72546","74062"));}
 @GetMapping("/health") public Map<String,String> health(){repository.categories();return Map.of("status","UP","database","PostgreSQL");}
 @GetMapping("/categories") public List<Category> categories(){return repository.categories();}
 @PostMapping("/categories") public ResponseEntity<Category> category(@Valid @RequestBody CategoryInput input){Category category=repository.createCategory(input.name());return ResponseEntity.created(URI.create("/api/categories/"+category.id())).body(category);}
 @GetMapping("/tasks") public List<Task> tasks(@RequestParam(required=false) Long categoryId,@RequestParam(required=false) Boolean completed){return repository.list(categoryId,completed);}
 @GetMapping("/tasks/{id}") public Task task(@PathVariable long id){return service.find(id);}
 @PostMapping("/tasks") public ResponseEntity<Task> create(@Valid @RequestBody TaskInput input){Task task=service.create(input);return ResponseEntity.created(URI.create("/api/tasks/"+task.id())).body(task);}
 @PutMapping("/tasks/{id}") public Task update(@PathVariable long id,@Valid @RequestBody TaskInput input){return service.update(id,input);}
 @DeleteMapping("/tasks/{id}") public ResponseEntity<Void> delete(@PathVariable long id){service.delete(id);return ResponseEntity.noContent().build();}
 @GetMapping("/tasks/statistics") public Statistics statistics(){return service.statistics();}
 @GetMapping("/tasks/{id}/events") public List<TaskEvent> events(@PathVariable long id){service.find(id);return repository.events(id);}
 @PostMapping("/tasks/move") public List<Task> move(@Valid @RequestBody MoveInput input){return service.move(input);}
}
