package com.misis.archapp.balance.command.model;

import com.misis.archapp.balance.command.CreateBalanceCommand;
import com.misis.archapp.balance.command.CreditBalanceCommand;
import com.misis.archapp.balance.command.DebitBalanceCommand;
import com.misis.archapp.balance.event.BalanceCreatedEvent;
import com.misis.archapp.balance.event.BalanceCreditedEvent;
import com.misis.archapp.balance.event.BalanceDebitedEvent;

import java.math.BigDecimal;
import java.util.UUID;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BalanceAggregate {

    @AggregateIdentifier
    private UUID userId;

    private BigDecimal balance = BigDecimal.ZERO;

    public BalanceAggregate() {
    }

    @CommandHandler
    public BalanceAggregate(CreateBalanceCommand cmd) {
        AggregateLifecycle.apply(new BalanceCreatedEvent(cmd.userId()));
    }

    @CommandHandler
    public void handle(CreditBalanceCommand cmd) {
        AggregateLifecycle.apply(
            new BalanceCreditedEvent(cmd.userId(), cmd.amount())
        );
    }

    @CommandHandler
    public void handle(DebitBalanceCommand cmd) {
        if (balance.compareTo(cmd.amount()) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        AggregateLifecycle.apply(
            new BalanceDebitedEvent(cmd.userId(), cmd.amount())
        );
    }

    @EventSourcingHandler
    public void on(BalanceCreatedEvent event) {
        this.userId = event.userId();
        this.balance = BigDecimal.ZERO;
    }

    @EventSourcingHandler
    public void on(BalanceCreditedEvent event) {
        this.balance = this.balance.add(event.amount());
    }

    @EventSourcingHandler
    public void on(BalanceDebitedEvent event) {
        this.balance = this.balance.subtract(event.amount());
    }
}