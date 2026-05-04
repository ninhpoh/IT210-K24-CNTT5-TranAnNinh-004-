package com.medisoft.it210k24cntt5trananninh0040405.service;

import com.medisoft.it210k24cntt5trananninh0040405.model.dto.ComponentCategoryDTO;
import com.medisoft.it210k24cntt5trananninh0040405.model.entity.ComponentCategory;
import com.medisoft.it210k24cntt5trananninh0040405.repository.ComponentCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class ComponentCategoryService {
    @Autowired
    private ComponentCategoryRepository componentCategoryRepository;

    public List<ComponentCategory> findAll() {
        return componentCategoryRepository.findAll();
    }

    public void  addComponent(ComponentCategoryDTO dto) {
        ComponentCategory componentCategory = ComponentCategory.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        componentCategoryRepository.save(componentCategory);
    }

    public ComponentCategory findById(Long id) {
        componentCategoryRepository.findById(id);
        return componentCategoryRepository.findById(id).get();
    }

    public void updateComponent(Long id,ComponentCategoryDTO dto) {
        ComponentCategory componentCategory = componentCategoryRepository.findById(id).orElse(null);
        componentCategory.setName(dto.getName());
        componentCategory.setDescription(dto.getDescription());
        componentCategoryRepository.save(componentCategory);
    }

    public void deleteComponent(Long id) {
        componentCategoryRepository.deleteById(id);
    }
}
