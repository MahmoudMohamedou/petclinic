package com.petclinic.practice;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.petclinic.core.Owner;
import com.petclinic.core.OwnerService;
import com.petclinic.core.Pet;


@SpringBootTest
public class OwnerServiceTest {

    private final OwnerService ownerService;

    @Autowired
    public OwnerServiceTest(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @BeforeEach
    public void setup() {
        Owner owner = new Owner(null, "joe", "satriani", 1000);

        owner.setPets(List.of(new Pet(null, "dog", "Luna"), new Pet(null, "cat", "Miro")));
        this.ownerService.save(owner);
    }

    @Test
    @Transactional
    public void shouldFindOwnerByFirstName() {

        String firstName = "joe";
        List<Owner> owners = this.ownerService.findByFirstName(firstName);

        for (Owner owner : owners)
            assertThat(owner.getFirstName()).isEqualTo(firstName);

    }

    @Test
    public void  shouldFindOwnerWithPets() {
        Owner owner = this.ownerService.findByFirstName("joe").get(0);
        assertThat(owner.getPets()).extracting(Pet::getName).contains("Luna", "Miro");
    }

}
