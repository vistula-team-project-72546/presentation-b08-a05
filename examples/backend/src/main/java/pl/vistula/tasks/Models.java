package pl.vistula.tasks;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;
import java.util.List;
public final class Models {
 private Models() {}
 public record Category(Long id, String name) {}
 public record Task(Long id, String title, String description, boolean completed, Long categoryId, String categoryName, long version) {}
 public record TaskInput(@NotBlank @Size(max=200) String title,@Size(max=3000) String description,@NotNull @Positive Long categoryId,@NotNull Boolean completed,@PositiveOrZero Long version) {}
 public record CategoryInput(@NotBlank @Size(max=80) String name) {}
 public record CategoryStatistics(Long categoryId,String categoryName,long total,long completed) {}
 public record Statistics(long total,long completed,long incomplete,double percentage,List<CategoryStatistics> categories) {}
 public record MoveInput(@NotEmpty @Size(max=100) List<@NotNull @Positive Long> taskIds,@NotNull @Positive Long categoryId) {}
 public record TaskEvent(Long id,Long taskId,String action,OffsetDateTime occurredAt) {}
}
