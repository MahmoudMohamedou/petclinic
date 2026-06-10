package com.petclinic.practice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.petclinic.core.Owner;
import com.petclinic.core.Pet;
import com.petclinic.core.Visit;
import com.petclinic.core.VisitService;


@SpringBootTest
public class VisitServiceTest {

    private final VisitService visitService;

    @Autowired
    public VisitServiceTest(VisitService visitService) {
        this.visitService = visitService;
    }

    // @BeforeEach
    // public void setup() {
    // var visit = new Visit(null, "V01-23", LocalDate.of(2013, 12, 21), "Teeth
    // whitening");
    // this.visitService.save(visit);
    // }

    @BeforeEach
    public void setup() {
        var visit = new Visit(null, "V01-23", LocalDate.of(2013, 12, 21), "Teeth whitening");
        visit.setPet(new Pet(null, "dog", "luna"));
        visit.setOwner(new Owner(null, "joe", "satriani", 1000));
        this.visitService.save(visit);
    }

    @Test
    @Transactional
    public void shouldFindByReferenceNumber() {

        String reference = "V01-23";
        Visit visit = this.visitService.findByReferenceNumber(reference);

        assertThat(visit.getReferenceNumber()).isEqualTo(reference);

    }

    @Test
    @Transactional
    public void shouldNotFindVisitWithReferenceNumber() {

        String reference = "V01-23sggsgsgs";
        Visit visit = this.visitService.findByReferenceNumber(reference);

        assertThat(visit).isEqualTo(null);

    }

    @Test
    @Transactional
    public void shouldFindVisitWithPet() {
        Visit visit = this.visitService.findByReferenceNumber("V01-23");
        assertThat(visit.getPet().getName()).isEqualTo("luna");
    }

    @Test
    @Transactional
    public void shouldFindVisitWithOwner() {
        Visit visit = this.visitService.findByReferenceNumber("V01-23");
        assertThat(visit.getOwner().getFirstName()).isEqualTo("joe");
    }

}
