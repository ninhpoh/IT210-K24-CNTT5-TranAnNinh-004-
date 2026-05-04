package com.medisoft.it210k24cntt5trananninh0040405.service;

import com.medisoft.it210k24cntt5trananninh0040405.model.dto.KeyboardPartDTO;
import com.medisoft.it210k24cntt5trananninh0040405.model.entity.KeyboardPart;
import com.medisoft.it210k24cntt5trananninh0040405.repository.KeyboardPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KeyboardPartService {
    @Autowired
    private KeyboardPartRepository  keyboardPartRepository;

    public List<KeyboardPart> findAll() {
        return keyboardPartRepository.findAll();
    }

    public void saveKeyboardPart(KeyboardPartDTO dto) {
        KeyboardPart keyboardPart = KeyboardPart.builder()
                .id(dto.getId())
                .partName(dto.getPartName())
                .manufacturer(dto.getManufacturer())
//                .components(dto.)
                .inStock(dto.isInStock())
                .build();
        keyboardPartRepository.save(keyboardPart);
    }
}