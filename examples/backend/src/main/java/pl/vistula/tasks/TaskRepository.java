package pl.vistula.tasks;
import java.util.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import pl.vistula.tasks.Models.*;
@Repository
public class TaskRepository {
 private final JdbcTemplate jdbc;
 private static final String SELECT="select t.id,t.title,t.description,t.completed,t.category_id,c.name as category_name,t.version from tasks t join categories c on c.id=t.category_id";
 public TaskRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private Task map(ResultSet r,int row)throws SQLException{return new Task(r.getLong("id"),r.getString("title"),r.getString("description"),r.getBoolean("completed"),r.getLong("category_id"),r.getString("category_name"),r.getLong("version"));}
 public List<Task> list(Long category,Boolean completed){
  StringBuilder sql=new StringBuilder(SELECT+" where 1=1");List<Object> args=new ArrayList<>();
  if(category!=null){sql.append(" and t.category_id=?");args.add(category);}
  if(completed!=null){sql.append(" and t.completed=?");args.add(completed);}
  sql.append(" order by t.id desc");return jdbc.query(sql.toString(),this::map,args.toArray());
 }
 public Optional<Task> find(long id){return jdbc.query(SELECT+" where t.id=?",this::map,id).stream().findFirst();}
 public boolean categoryExists(long id){return Boolean.TRUE.equals(jdbc.queryForObject("select exists(select 1 from categories where id=?)",Boolean.class,id));}
 public long insert(TaskInput input){return jdbc.queryForObject("insert into tasks(title,description,completed,category_id) values (?,?,?,?) returning id",Long.class,input.title().strip(),input.description()==null?"":input.description().strip(),input.completed(),input.categoryId());}
 public int update(long id,TaskInput input,long version){return jdbc.update("update tasks set title=?,description=?,completed=?,category_id=?,version=version+1 where id=? and version=?",input.title().strip(),input.description()==null?"":input.description().strip(),input.completed(),input.categoryId(),id,version);}
 public int delete(long id){return jdbc.update("delete from tasks where id=?",id);}
 public void event(long id,String action){jdbc.update("insert into task_events(task_id,action) values (?,?)",id,action);}
 public List<Category> categories(){return jdbc.query("select id,name from categories order by name",(r,n)->new Category(r.getLong(1),r.getString(2)));}
 public Category createCategory(String name){return jdbc.queryForObject("insert into categories(name) values (?) returning id,name",(r,n)->new Category(r.getLong(1),r.getString(2)),name.strip());}
 public List<CategoryStatistics> counts(){return jdbc.query("select c.id,c.name,count(t.id) as total,count(t.id) filter(where t.completed) as completed from categories c left join tasks t on t.category_id=c.id group by c.id,c.name order by c.name",(r,n)->new CategoryStatistics(r.getLong(1),r.getString(2),r.getLong(3),r.getLong(4)));}
 public List<TaskEvent> events(long id){return jdbc.query("select id,task_id,action,occurred_at from task_events where task_id=? order by id",(r,n)->new TaskEvent(r.getLong(1),r.getLong(2),r.getString(3),r.getObject(4,java.time.OffsetDateTime.class)),id);}
}
