package kegly.organisation.schoolconsoleapp.service.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseResponseDto {
    @NotBlank
    private String name;
    @NotBlank
    private String description;
}
