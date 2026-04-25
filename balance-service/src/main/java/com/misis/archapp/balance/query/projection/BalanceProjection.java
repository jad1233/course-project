package com.misis.archapp.balance.query.projection;

import com.misis.archapp.balance.event.BalanceCreatedEvent;
import com.misis.archapp.balance.event.BalanceCreditedEvent;
import com.misis.archapp.balance.event.BalanceDebitedEvent;
import com.misis.archapp.balance.query.*;

import jakarta.persistence.EntityNotFoundException;

import java.math.BigDecimal;
import java.time.Instant;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class BalanceProjection {

    private final BalanceViewRepository viewRepo;
    private final BalanceHistoryRepository historyRepo;

    public BalanceProjection(
            BalanceViewRepository viewRepo,
            BalanceHistoryRepository historyRepo
    ) {
        this.viewRepo = viewRepo;
        this.historyRepo = historyRepo;
    }

    @EventHandler
    public void on(BalanceCreatedEvent e) {

        viewRepo.save(
            new BalanceView()
                .setUserId(e.userId())
                .setBalance(BigDecimal.ZERO)
        );

        historyRepo.save(
            new BalanceHistoryEntry()
                .setUserId(e.userId())
                .setType("CREATE")
                .setAmount(BigDecimal.ZERO)
                .setTimestamp(Instant.now())
        );
    }

    @EventHandler
    public void on(BalanceCreditedEvent e) {

        BalanceView view = viewRepo.findById(e.userId())
            .orElseThrow(EntityNotFoundException::new);

        view.setBalance(view.getBalance().add(e.amount()));
        viewRepo.save(view);

        historyRepo.save(
            new BalanceHistoryEntry()
                .setUserId(e.userId())
                .setType("CREDIT")
                .setAmount(e.amount())
                .setTimestamp(Instant.now())
        );
    }

    @EventHandler
    public void on(BalanceDebitedEvent e) {

        BalanceView view = viewRepo.findById(e.userId())
            .orElseThrow(EntityNotFoundException::new);

        view.setBalance(view.getBalance().subtract(e.amount()));
        viewRepo.save(view);

        historyRepo.save(
            new BalanceHistoryEntry()
                .setUserId(e.userId())
                .setType("DEBIT")
                .setAmount(e.amount())
                .setTimestamp(Instant.now())
        );
    }
}