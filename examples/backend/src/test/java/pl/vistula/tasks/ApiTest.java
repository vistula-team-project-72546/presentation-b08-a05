package pl.vistula.tasks;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.MediaType;
import io.zonky.test.db.postgres.embedded.EmbeddedPostgres;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {
 static EmbeddedPostgres pg;
 static {try{pg=EmbeddedPostgres.builder().setServerConfig("unix_socket_directories", "").start();}catch(Exception e){throw new RuntimeException(e);}}
 @DynamicPropertySource static void properties(DynamicPropertyRegistry r){r.add("spring.datasource.url",()->pg.getJdbcUrl("postgres","postgres"));r.add("spring.datasource.username",()->"postgres");r.add("spring.datasource.password",()->"postgres");}
 @Autowired MockMvc mvc;@Autowired JdbcTemplate jdbc;@Autowired ObjectMapper mapper;
 long category;
 @BeforeEach void setup(){jdbc.update("delete from task_events");jdbc.update("delete from tasks");jdbc.update("delete from categories");category=jdbc.queryForObject("insert into categories(name) values ('Test') returning id",Long.class);}
 String input(String title,long category,long version){return "{\"title\":\""+title+"\",\"description\":\"Demo\",\"completed\":false,\"categoryId\":"+category+",\"version\":"+version+"}";}
 long create()throws Exception{return mapper.readTree(mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(input("Read SQL",category,0))).andExpect(status().isCreated()).andExpect(header().exists("Location")).andReturn().getResponse().getContentAsString()).get("id").asLong();}
 @Test void crudAndAudit()throws Exception{long id=create();mvc.perform(get("/api/tasks/"+id)).andExpect(jsonPath("$.categoryName").value("Test"));mvc.perform(put("/api/tasks/"+id).contentType(MediaType.APPLICATION_JSON).content(input("Updated SQL",category,0))).andExpect(status().isOk()).andExpect(jsonPath("$.version").value(1));mvc.perform(get("/api/tasks/"+id+"/events")).andExpect(jsonPath("$.length()").value(2));mvc.perform(delete("/api/tasks/"+id)).andExpect(status().isNoContent());mvc.perform(get("/api/tasks/"+id)).andExpect(status().isNotFound());}
 @Test void staleUpdatesReturn409()throws Exception{long id=create();mvc.perform(put("/api/tasks/"+id).contentType(MediaType.APPLICATION_JSON).content(input("Fresh",category,0))).andExpect(status().isOk());mvc.perform(put("/api/tasks/"+id).contentType(MediaType.APPLICATION_JSON).content(input("Stale",category,0))).andExpect(status().isConflict());mvc.perform(get("/api/tasks/"+id)).andExpect(jsonPath("$.title").value("Fresh"));}
 @Test void bulkMoveRollsBackOnMissingTask()throws Exception{long id=create();long other=jdbc.queryForObject("insert into categories(name) values ('Other') returning id",Long.class);mvc.perform(post("/api/tasks/move").contentType(MediaType.APPLICATION_JSON).content("{\"taskIds\":["+id+",99999999],\"categoryId\":"+other+"}")).andExpect(status().isNotFound());assertEquals(category,jdbc.queryForObject("select category_id from tasks where id=?",Long.class,id));assertEquals(1,jdbc.queryForObject("select count(*) from task_events where task_id=?",Integer.class,id));}
 @Test void filtersAndStatistics()throws Exception{create();mvc.perform(get("/api/tasks").param("categoryId",String.valueOf(category)).param("completed","false")).andExpect(jsonPath("$.length()").value(1));mvc.perform(get("/api/tasks").param("completed","true")).andExpect(jsonPath("$.length()").value(0));mvc.perform(get("/api/tasks/statistics")).andExpect(jsonPath("$.total").value(1)).andExpect(jsonPath("$.incomplete").value(1));}
 @Test void validationAndConstraints()throws Exception{mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(input("   ",category,0))).andExpect(status().isBadRequest());mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content(input("Missing category",99999999,0))).andExpect(status().isBadRequest());mvc.perform(post("/api/categories").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Test\"}")).andExpect(status().isConflict());mvc.perform(post("/api/tasks").contentType(MediaType.APPLICATION_JSON).content("{")).andExpect(status().isBadRequest());}
 @Test void emptyStatsAndPublicInfo()throws Exception{mvc.perform(get("/api/tasks/statistics")).andExpect(jsonPath("$.percentage").value(0.0));mvc.perform(get("/api/info")).andExpect(jsonPath("$.studentIds[0]").value("72546"));}
}
