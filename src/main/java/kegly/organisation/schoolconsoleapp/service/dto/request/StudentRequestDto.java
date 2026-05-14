package kegly.organisation.schoolconsoleapp.service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentRequestDto {
    @NotNull
    private Long groupId;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private Set<Long> courseIds;
}
