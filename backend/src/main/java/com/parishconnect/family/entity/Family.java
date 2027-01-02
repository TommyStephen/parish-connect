
package com.parishconnect.family.entity;

import com.parishconnect.familyunit.entity.FamilyUnit;
import com.parishconnect.member.entity.Member;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "families")
public class Family {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Every Family belongs to one Family Unit.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "family_unit_id", nullable = false)
    private FamilyUnit familyUnit;

    // Member designated as the head of this Family.
    // Can be null until Members are registered.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "head_of_family_id")
    private Member headOfFamily;

    // Optional family contact number.
    @Column(length = 20)
    private String phoneNumber;

    // Residential address of the Family.
    @Column(length = 500)
    private String address;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // Required by JPA.
    protected Family() {
    }

    // Create a Family with its mandatory Family Unit.
    public Family(FamilyUnit familyUnit, String phoneNumber, String address) {
        this.familyUnit = familyUnit;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.active = true;
    }

    // Assign a Member as the head of this Family.
    public void assignHeadOfFamily(Member member) {

        if (member == null) {
            throw new IllegalArgumentException(
                    "Head of Family cannot be null."
            );
        }

        if (member.getFamily() == null ||
                !Objects.equals(member.getFamily().getId(), this.id)) {

            throw new IllegalArgumentException(
                    "Head of Family must belong to this Family."
            );
        }

        this.headOfFamily = member;
    }

    // Update family contact number.
    public void changePhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Update family residential address.
    public void changeAddress(String address) {
        this.address = address;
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

    public FamilyUnit getFamilyUnit() {
        return familyUnit;
    }

    public Member getHeadOfFamily() {
        return headOfFamily;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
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
