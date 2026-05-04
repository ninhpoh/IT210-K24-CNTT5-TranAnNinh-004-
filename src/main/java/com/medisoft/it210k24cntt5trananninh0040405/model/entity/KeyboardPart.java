package com.medisoft.it210k24cntt5trananninh0040405.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "keyboard")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String partName;

    private String manufacturer;

    private double price;

    private LocalDate releaseDate;

    private String partImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "components_id")
    private ComponentCategory components;

    private boolean inStock;
}
