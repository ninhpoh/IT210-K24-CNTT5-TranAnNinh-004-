package com.medisoft.it210k24cntt5trananninh0040405.repository;

import com.medisoft.it210k24cntt5trananninh0040405.model.entity.KeyboardPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KeyboardPartRepository extends JpaRepository<KeyboardPart, Long> {
}
