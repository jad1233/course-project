package com.misis.archapp.balance.api;

import com.misis.archapp.balance.command.CreateBalanceCommand;
import com.misis.archapp.balance.command.CreditBalanceCommand;
import com.misis.archapp.balance.command.DebitBalanceCommand;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/balances")
public class BalanceCommandController {

    private final CommandGateway commandGateway;

    public BalanceCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/{userId}/create")
    public CompletableFuture<String> create(@PathVariable UUID userId) {
        return commandGateway.send(new CreateBalanceCommand(userId));
    }

    @PostMapping("/{userId}/credit")
    public CompletableFuture<Void> credit(
            @PathVariable UUID userId,
            @RequestBody BigDecimal amount
    ) {
        return commandGateway.send(
            new CreditBalanceCommand(userId, amount)
        );
    }

    @PostMapping("/{userId}/debit")
    public CompletableFuture<Void> debit(
            @PathVariable UUID userId,
            @RequestBody BigDecimal amount
    ) {
        return commandGateway.send(
            new DebitBalanceCommand(userId, amount)
        );
    }
}