package az.edu.itbrains.job.dtos.category;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CategoryHomeDto {
    private Long id;
    private String name;
    private Integer vacancyCount;
}
