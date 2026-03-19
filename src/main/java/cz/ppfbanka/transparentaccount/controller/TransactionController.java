package cz.ppfbanka.transparentaccount.controller;

import cz.ppfbanka.transparentaccount.dto.DailySummaryDto;
import cz.ppfbanka.transparentaccount.dto.TransactionDto;
import cz.ppfbanka.transparentaccount.service.TransactionService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/accounts")
@Validated
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /**
     * GET /accounts/{accountNumber}/transactions
     *
     * Returns all transactions for the given transparent account.
     *
     * @param accountNumber the account number (digits only, 1-20 chars)
     * @return list of transactions in JSON format
     */
    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<List<TransactionDto>> getTransactions(
            @PathVariable
            @NotBlank(message = "Account number must not be blank")
            @Pattern(regexp = "^\\d{1,20}$", message = "Account number must contain only digits (1-20 characters)")
            String accountNumber) {

        List<TransactionDto> transactions = transactionService.getTransactions(accountNumber);
        return ResponseEntity.ok(transactions);
    }

    /**
     * GET /accounts/{accountNumber}/transactions/daily-summary?date=19-10-2022
     *
     * Returns the net sum of all transactions for the given account on a specific date.
     * Credits (CRDT) are added, debits (DBIT) are subtracted.
     *
     * @param accountNumber the account number (digits only, 1-20 chars)
     * @param date the date in  ISO format (yyyy-MM-dd)
     * @return daily summary with account number, date and total amount
     */
    @GetMapping("/{accountNumber}/transactions/daily-summary")
    public ResponseEntity<DailySummaryDto> getDailySummary(
            @PathVariable
            @NotBlank(message = "Account number must not be blank")
            @Pattern(regexp = "^\\d{1,20}$", message = "Account number must contain only digits (1-20 characters)")
            String accountNumber,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        DailySummaryDto summary = transactionService.getDailySummary(accountNumber, date);
        return ResponseEntity.ok(summary);
    }
}
