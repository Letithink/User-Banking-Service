package com.example.userbanking.application.port.in;

import com.example.userbanking.domain.Transfer;
import java.math.BigDecimal;
import java.util.UUID;

public interface SendMoneyUseCase {
    Transfer sendMoney(UUID fromAccountId, UUID toAccountId, BigDecimal amount);
}
