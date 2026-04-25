package com.misis.archapp.balance.event;

import java.math.BigDecimal;
import java.util.UUID;

public record BalanceDebitedEvent(
    UUID userId,
    BigDecimal amount
) {
}