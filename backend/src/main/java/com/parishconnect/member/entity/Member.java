
package com.parishconnect.member.entity;

import com.parishconnect.family.entity.Family;
import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==========================================
    // 1. FAMILY DETAILS
    // ==========================================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "family_id", nullable = false)
    private Family family;

    private String relationshipToHead;

    // ==========================================
    // 2. PERSONAL DETAILS
    // ==========================================

    @Column(nullable = false, length = 100)
    private String name;

    private LocalDate dateOfBirth;

    private String gender;

    // ==========================================
    // 3. CONTACT DETAILS
    // ==========================================

    private String mobileNumber;

    private String email;

    // ==========================================
    // 4. EDUCATIONAL DETAILS
    // ==========================================

    private String qualification;

    // ==========================================
    // 5. PROFESSIONAL DETAILS
    // ==========================================

    private String profession;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private EmploymentStatus employmentStatus;

    private String workCountry;

    // ==========================================
    // 6. MARITAL DETAILS
    // ==========================================

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private MaritalStatus maritalStatus;

    // ==========================================
    // 7. CHURCH MEMBERSHIP DETAILS
    // ==========================================

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LifeStatus lifeStatus = LifeStatus.ALIVE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MembershipStatus membershipStatus =
            MembershipStatus.ACTIVE;

    private LocalDate dateOfDeath;

    // ==========================================
    // 8. SYSTEM FIELDS
    // ==========================================

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    // ==========================================
    // CONSTRUCTORS
    // ==========================================

    // Required by JPA
    protected Member() {
    }

    public Member(
            Family family,
            String relationshipToHead,
            String name,
            LocalDate dateOfBirth,
            String gender
    ) {
        this.family = family;
        this.relationshipToHead = relationshipToHead;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.lifeStatus = LifeStatus.ALIVE;
        this.membershipStatus = MembershipStatus.ACTIVE;
    }

    // ==========================================
    // UPDATE METHODS
    // ==========================================

    public void updatePersonalDetails(
            String name,
            LocalDate dateOfBirth,
            String gender
    ) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }

    public void updateContactDetails(
            String mobileNumber,
            String email
    ) {
        this.mobileNumber = mobileNumber;
        this.email = email;
    }

    public void updateEducationAndProfession(
            String qualification,
            String profession,
            EmploymentStatus employmentStatus,
            String workCountry
    ) {
        this.qualification = qualification;
        this.profession = profession;
        this.employmentStatus = employmentStatus;
        this.workCountry = workCountry;
    }

    public void updateMaritalStatus(MaritalStatus maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public void updateMembershipStatus(
            MembershipStatus membershipStatus
    ) {
        this.membershipStatus = membershipStatus;
    }

    public void markAsDeceased(LocalDate dateOfDeath) {
        this.lifeStatus = LifeStatus.DECEASED;
        this.dateOfDeath = dateOfDeath;
    }

    public void updateRelationshipToHead(String relationship) {
        this.relationshipToHead = relationship;
    }

    // ==========================================
    // JPA LIFECYCLE CALLBACKS
    // ==========================================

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

    // ==========================================
    // GETTERS
    // ==========================================

    public Long getId() {
        return id;
    }

    public Family getFamily() {
        return family;
    }

    public String getRelationshipToHead() {
        return relationshipToHead;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getQualification() {
        return qualification;
    }

    public String getProfession() {
        return profession;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public String getWorkCountry() {
        return workCountry;
    }

    public MaritalStatus getMaritalStatus() {
        return maritalStatus;
    }

    public LifeStatus getLifeStatus() {
        return lifeStatus;
    }

    public MembershipStatus getMembershipStatus() {
        return membershipStatus;
    }

    public LocalDate getDateOfDeath() {
        return dateOfDeath;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
