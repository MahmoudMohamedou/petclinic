package com.petclinic.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
public class VisitServiceUnitTest {

    @MockitoBean
    private VisitRepository visitRepository;

    private final VisitService visitService;


    @Autowired
    public VisitServiceUnitTest(VisitService visitService) {
        this.visitService = visitService;
    }

    @Test
    public void shouldFindVisitByReferenceNumber() {
        var visit = new Visit(123L, "V00-56", null, null);

        when(this.visitRepository.findByReferenceNumber("V00-56")).thenReturn(visit);

        assertThat(this.visitService.findByReferenceNumber("V00-56").getId()).isEqualTo(123L);

    }

}
