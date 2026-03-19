package cz.ppfbanka.transparentaccount.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TransactionDto {

    private AmountDto amount;
    private String bankref;
    private LocalDate bookingDate;
    private CounterPartyAccountDto counterPartyAccount;
    private String creditDebitIndicator;
    private DetailsDto details;
    private String id;
    private String ownAccountNumber;
    private LocalDate postingDate;
    private String productBankRef;
    private String constantSymbol;
    private String specificSymbol;
    private String statementNumber;
    private String statementPeriod;
    private String transactionId;
    private String transactionType;
    private Integer transactionTypeCode;
    private String variableSymbol;
}
