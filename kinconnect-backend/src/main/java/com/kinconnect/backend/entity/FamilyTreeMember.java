package com.kinconnect.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "family_tree_members",
        uniqueConstraints = @UniqueConstraint(name = "uq_tree_person", columnNames = {"tree_id", "person_id"})
)
public class FamilyTreeMember {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "tree_id", nullable = false)
        private FamilyTree tree;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "person_id", nullable = false)
        private Person person;

        @Column(name = "added_at", insertable = false, updatable = false)
        private Instant addedAt;

        // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public FamilyTree getTree() {
        return tree;
    }

    public void setTree(FamilyTree tree) {
        this.tree = tree;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Instant getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(Instant addedAt) {
        this.addedAt = addedAt;
    }
}
