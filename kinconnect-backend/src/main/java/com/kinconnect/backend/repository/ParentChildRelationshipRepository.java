package com.kinconnect.backend.repository;

import com.kinconnect.backend.entity.ParentChildRelationship;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ParentChildRelationshipRepository extends JpaRepository<ParentChildRelationship, Long> {
        List<ParentChildRelationship> findByParentIdInOrChildIdIn(List<Long> parentIds, List<Long> childIds);
        boolean existsByParentIdAndChildId(Long parentId, Long childId);
}
