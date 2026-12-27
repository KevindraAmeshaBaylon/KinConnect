package com.kinconnect.backend.repository;

import com.kinconnect.backend.entity.SpouseRelationship;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SpouseRelationshipRepository extends JpaRepository<SpouseRelationship, Long> {
        List<SpouseRelationship> findByPersonOneIdInOrPersonTwoIdIn(List<Long> idsOne, List<Long> idsTwo);
        boolean existsByPersonOneIdAndPersonTwoId(Long personOneId, Long personTwoId);
}
