
package com.parishconnect.parish.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "parishes")
public class Parish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 500)
    private String address;

    @Column(length = 20)
    private String phone;

    @Column(length = 254)
    private String email;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;


    // Required by JPA
    protected Parish() {
    }


    // Constructor for creating a Parish
    public Parish(String name, String address,
                  String phone, String email) {

        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.active = true;
    }


    // Update Parish details
    public void updateDetails(String name, String address,
                              String phone, String email) {

        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }


    // Activate Parish
    public void activate() {
        this.active = true;
    }


    // Deactivate Parish
    public void deactivate() {
        this.active = false;
    }


    // Set timestamps before inserting
    @PrePersist
    protected void onCreate() {

        Instant now = Instant.now();

        createdAt = now;
        updatedAt = now;
    }


    // Update timestamp before updating
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }


    // Getters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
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
