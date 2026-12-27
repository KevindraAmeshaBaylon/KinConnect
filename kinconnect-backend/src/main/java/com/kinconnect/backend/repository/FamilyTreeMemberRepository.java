package com.kinconnect.backend.repository;

import com.kinconnect.backend.entity.FamilyTreeMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FamilyTreeMemberRepository extends JpaRepository<FamilyTreeMember, Long> {
        List<FamilyTreeMember> findByTreeId(Long treeId);
        Optional<FamilyTreeMember> findByTreeIdAndPersonId(Long treeId, Long personId);
        boolean existsByTreeIdAndPersonId(Long treeId, Long personId);
}
