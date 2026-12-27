package com.kinconnect.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(
        name = "parent_child_relationships",
        uniqueConstraints = @UniqueConstraint(name = "uq_parent_child", columnNames = {"parent_id", "child_id"})
)
public class ParentChildRelationship {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "parent_id", nullable = false)
        private Person parent;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "child_id", nullable = false)
        private Person child;

        @Column(name = "relationship_type", length = 30)
        private String relationshipType;

        // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Person getParent() {
        return parent;
    }

    public void setParent(Person parent) {
        this.parent = parent;
    }

    public Person getChild() {
        return child;
    }

    public void setChild(Person child) {
        this.child = child;
    }

    public String getRelationshipType() {
        return relationshipType;
    }

    public void setRelationshipType(String relationshipType) {
        this.relationshipType = relationshipType;
    }
}
