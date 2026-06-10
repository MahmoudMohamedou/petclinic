package com.petclinic.core;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;



public interface VisitRepository extends JpaRepository<Visit, Long> {

    Optional<Visit> findById(Long id);

    Visit findByReferenceNumber(String reference) ;
    // Visit save(Visit visit);
    
    // {
    //     return new Visit( 1L, "V00-11", LocalDate.now(), "stomac problem");
    // }

}
