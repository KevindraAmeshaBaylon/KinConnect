package com.kinconnect.backend.repository;

import com.kinconnect.backend.entity.FamilyTree;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface FamilyTreeRepository extends JpaRepository<FamilyTree, Long> {
        List<FamilyTree> findByOwnerId(Long ownerId);
        Optional<FamilyTree> findByIdAndOwnerId(Long id, Long ownerId);
}
