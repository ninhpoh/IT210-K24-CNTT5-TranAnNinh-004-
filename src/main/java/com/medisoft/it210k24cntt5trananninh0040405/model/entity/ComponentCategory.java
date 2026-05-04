package com.medisoft.it210k24cntt5trananninh0040405.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "components")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class ComponentCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    @OneToMany(mappedBy = "components", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<KeyboardPart> keyboardParts = new ArrayList<>();
}
