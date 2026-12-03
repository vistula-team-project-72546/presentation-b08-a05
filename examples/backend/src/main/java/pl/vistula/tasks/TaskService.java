package pl.vistula.tasks;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;
import pl.vistula.tasks.Models.*;
@Service
public class TaskService {
 private final TaskRepository repository;
 public TaskService(TaskRepository repository){this.repository=repository;}
 public Task find(long id){return repository.find(id).orElseThrow(()->new ResponseStatusException(NOT_FOUND,"Task not found"));}
 private void checkCategory(long id){if(!repository.categoryExists(id))throw new ResponseStatusException(BAD_REQUEST,"Category does not exist");}
 @Transactional public Task create(TaskInput input){checkCategory(input.categoryId());long id=repository.insert(input);repository.event(id,"CREATED");return find(id);}
 @Transactional public Task update(long id,TaskInput input){
  Task previous=find(id);checkCategory(input.categoryId());
  if(input.version()==null)throw new ResponseStatusException(BAD_REQUEST,"The current task version is required for updates");
  if(repository.update(id,input,input.version())!=1)throw new ResponseStatusException(CONFLICT,"Task changed. Refresh before editing again");
  repository.event(id,"UPDATED");return find(id);
 }
 @Transactional public void delete(long id){find(id);if(repository.delete(id)!=1)throw new ResponseStatusException(NOT_FOUND,"Task not found");}
 @Transactional public List<Task> move(MoveInput input){
  checkCategory(input.categoryId());List<Task> moved=new ArrayList<>();
  for(Long id:input.taskIds()){
   Task task=find(id);
   TaskInput update=new TaskInput(task.title(),task.description(),input.categoryId(),task.completed(),task.version());
   if(repository.update(id,update,task.version())!=1)throw new ResponseStatusException(CONFLICT,"Concurrent task update");
   repository.event(id,"MOVED");moved.add(find(id));
  }
  return moved;
 }
 public Statistics statistics(){
  List<CategoryStatistics> categories=repository.counts();long total=categories.stream().mapToLong(CategoryStatistics::total).sum();long done=categories.stream().mapToLong(CategoryStatistics::completed).sum();
  return new Statistics(total,done,total-done,total==0?0.0:100.0*done/total,categories);
 }
}
