package pl.vistula.tasks;
import io.zonky.test.db.postgres.embedded.EmbeddedPostgres;
import java.nio.file.Path;
import org.springframework.boot.SpringApplication;
public class DemoLauncher {
 public static void main(String[] args)throws Exception{
  EmbeddedPostgres pg=EmbeddedPostgres.builder().setDataDirectory(Path.of(".demo-postgres")).setCleanDataDirectory(false).setServerConfig("synchronous_commit","on").setServerConfig("unix_socket_directories", "").start();
  System.setProperty("spring.datasource.url",pg.getJdbcUrl("postgres","postgres"));
  System.setProperty("spring.datasource.username","postgres");
  System.setProperty("spring.datasource.password","postgres");
  Runtime.getRuntime().addShutdownHook(new Thread(()->{try{pg.close();}catch(Exception ignored){}}));
  SpringApplication.run(Application.class,args);
 }
}
