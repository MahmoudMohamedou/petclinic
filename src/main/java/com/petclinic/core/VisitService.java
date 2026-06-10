package com.petclinic.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityNotFoundException;


@Service
public class VisitService {
    private final VisitRepository visitRepository;

    // @Value("${my.app.userName}")
    // private String userName;

    // private final Environment env;

    @Autowired
    public VisitService(VisitRepository visitRepository) {
        this.visitRepository = visitRepository;
        // this.env = env;
        // this.userName = userName;

        // System.out.println("Custom Env: " + this.env.getProperty("my.app.userName"));
    }

    public Visit findByReferenceNumber(String reference) {
        return this.visitRepository.findByReferenceNumber(reference);
    }

    public Visit save(Visit visit) {
        return this.visitRepository.save(visit);
    }

    public Visit findById(Long id) {
        var visit = this.visitRepository.findById(id).orElse(null);

        if (null == visit) {
            throw new EntityNotFoundException("Visit with id = %d was not found.".formatted(id));
        }

        return visit;
    }

    // public String getUserName() {
    // return this.userName;
    // }

    @PostConstruct
    public void debug() {
        System.out.println("WORKING DIR = " + System.getProperty("user.dir"));
        //System.out.println("USERNAME = " + this.userName);

    }

}
