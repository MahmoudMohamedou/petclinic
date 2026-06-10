package com.petclinic.core;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Visit {

    @Id @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String referenceNumber;
    private LocalDate date;
    private String purpose;

    @OneToOne(cascade = { CascadeType.PERSIST })
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @OneToOne(cascade = { CascadeType.PERSIST })
    @JoinColumn(name = "owner_id")
    private Owner owner;

    public Visit() {}
    
    public Visit(Long id, String referenceNumber, LocalDate date, String purpose) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.date = date;
        this.purpose = purpose;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public Long getId() {
        return id;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public Pet getPet() {
        return pet;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    } 
}
