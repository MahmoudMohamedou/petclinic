package com.petclinic.practice;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.petclinic.core.Owner;
import com.petclinic.core.OwnerService;

@SpringBootTest
public class OwnerServiceTransactionsTest {

    private final OwnerService ownerService;

    @Autowired
    public OwnerServiceTransactionsTest(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @Test
    @Transactional
    public void shouldTransferFunds() {
        var ownerToCredit = ownerService.save(new Owner(null, "Jimi", "Hendrix", 0));
        var ownerToDebit = ownerService.save(new Owner(null, "Robert", "Plant", 1000));
        ownerService.transferFunds(ownerToCredit, ownerToDebit, 200);
        var ownerToCreditRetrieved = ownerService.findByFirstName("Jimi").getFirst();
        assertThat(ownerToCreditRetrieved.getAccountStatement()).isEqualTo(200);
        var ownerToDebitRetrieved = (Owner) ownerService.findByFirstName("Robert").getFirst();
        assertThat(ownerToDebitRetrieved.getAccountStatement()).isEqualTo(800);
    }

    @Test
    @Transactional
    public void shouldFailTransferBecauseAmountBelowZero() {

        var ownerToCredit = ownerService.save(new Owner(null, "Jimi", "Hendrix", 0));
        var ownerToDebit = ownerService.save(new Owner(null, "Robert", "Plant", 1000));

        assertThatThrownBy(() -> {
            ownerService.transferFunds(ownerToCredit, ownerToDebit, 2000);
        }).isInstanceOf(RuntimeException.class);
        
    }

    @Test
    @Transactional
    public void shouldRunInTransaction() {
        assertThat(TransactionSynchronizationManager.isActualTransactionActive()).isTrue();
    }
}
