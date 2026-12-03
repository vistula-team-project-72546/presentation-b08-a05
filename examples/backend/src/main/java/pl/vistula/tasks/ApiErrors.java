package pl.vistula.tasks;
import java.util.*;
import java.time.Instant;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
@RestControllerAdvice
public class ApiErrors {
 @ExceptionHandler(ResponseStatusException.class) public ResponseEntity<Map<String,Object>> expected(ResponseStatusException e){return error(e.getStatusCode(),e.getReason());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException e){return error(HttpStatus.BAD_REQUEST,e.getBindingResult().getFieldErrors().stream().map(f->f.getField()+": "+f.getDefaultMessage()).distinct().reduce((a,b)->a+"; "+b).orElse("Invalid input"));}
 @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class}) public ResponseEntity<Map<String,Object>> malformed(Exception e){return error(HttpStatus.BAD_REQUEST,"Invalid JSON or query parameter");}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,Object>> constraint(Exception e){return error(HttpStatus.CONFLICT,"A database constraint rejected this change");}
 private ResponseEntity<Map<String,Object>> error(HttpStatusCode code,String message){return ResponseEntity.status(code).body(Map.of("status",code.value(),"message",message,"timestamp",Instant.now().toString()));}
}
