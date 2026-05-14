package kegly.organisation.schoolconsoleapp.service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@NotBlank
@Getter
@Setter
public class GroupRequestDto {
    @NotBlank
    @Size(min = 1, max = 10)
    String name;
}