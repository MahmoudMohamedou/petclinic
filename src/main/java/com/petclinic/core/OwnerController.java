package com.petclinic.core;

import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class OwnerController {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }


    @Operation(summary = "Find an owner by its id")
    @GetMapping("/owner/{id}")
    public Owner findById( 
       @Parameter(description = "Owner id") 
        @PathVariable Long id) {
        return this.ownerService.findById(id);
    }

    @GetMapping("/owner/search")
    public List<Owner> findByFirtName(@RequestParam String firstName) {
        return this.ownerService.findByFirstName(firstName);
    }

    @PostMapping("/owner")
    public Owner save(@RequestBody Owner owner) {
        return this.ownerService.save(owner);
    }

}
