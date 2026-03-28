package az.edu.itbrains.job.dtos.company;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class CompanyHomeDto {
    private Long id;
    private String name;
    private Integer vacancyCount;
}
