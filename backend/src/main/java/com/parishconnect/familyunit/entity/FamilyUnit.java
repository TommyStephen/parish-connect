
package com.parishconnect.familyunit.entity;

import com.parishconnect.parish.entity.Parish;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
        name = "family_units",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_family_unit_parish_name",
                        columnNames = {"parish_id", "name"}
                ),
                @UniqueConstraint(
                        name = "uk_family_unit_parish_number",
                        columnNames = {"parish_id", "number"}
                )
        }
)
public class FamilyUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Every Family Unit must belong to one Parish.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parish_id", nullable = false)
    private Parish parish;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false)
    private Integer number;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // Required by JPA.
    protected FamilyUnit() {
    }

    public FamilyUnit(Parish parish, String name, Integer number) {
        this.parish = parish;
        this.name = name;
        this.number = number;
        this.active = true;
    }

    // Update the unit's details without changing its Parish.
    public void updateDetails(String name, Integer number) {
        this.name = name;
        this.number = number;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Parish getParish() {
        return parish;
    }

    public String getName() {
        return name;
    }

    public Integer getNumber() {
        return number;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
