package com.medisoft.it210k24cntt5trananninh0040405.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComponentCategoryDTO {

    @NotBlank(message = "Khong dc de trong muc nay")
    private String name;

    @NotBlank(message = "Khong dc de trong muc nay")
    private String description;
}
