package com.medisoft.it210k24cntt5trananninh0040405.model.dto;

import com.medisoft.it210k24cntt5trananninh0040405.model.entity.ComponentCategory;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KeyboardPartDTO {
    private Long id;

    @NotBlank(message = "Khong dc de trong muc nay")
    private String partName;

    @NotBlank(message = "Khong dc de trong muc nay")
    private String manufacturer;

    private double price;

    @Past(message = "Phai la ngay trong qua khu")
    private LocalDate releaseDate;

    private MultipartFile partImage;

    private Long components_id;

    private boolean inStock;
}
