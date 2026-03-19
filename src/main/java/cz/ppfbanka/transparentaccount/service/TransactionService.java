package cz.ppfbanka.transparentaccount.service;

import cz.ppfbanka.transparentaccount.dto.DailySummaryDto;
import cz.ppfbanka.transparentaccount.dto.TransactionDto;
import cz.ppfbanka.transparentaccount.entity.Transaction;
import cz.ppfbanka.transparentaccount.exception.AccountNotFoundException;
import cz.ppfbanka.transparentaccount.mapper.TransactionMapper;
import cz.ppfbanka.transparentaccount.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    public TransactionService(TransactionRepository transactionRepository, TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }

    /**
     * Returns all transactions for the given account number.
     * Note on concurrency: This is a read-only operation. The @Transactional(readOnly = true)
     * annotation ensures a consistent snapshot of data at the database level (repeatable read).
     * No explicit locking (e.g. ReentrantReadWriteLock) is needed here because:
     * 1. There are no shared mutable in-memory data structures being accessed.
     * 2. Each thread gets its own Hibernate session/persistence context.
     * 3. The database transaction isolation level handles concurrent reads correctly.
     * If this service were to cache results in a shared in-memory structure,
     * a ReadWriteLock would be appropriate to protect concurrent access.
     */
    @Transactional(readOnly = true)
    public List<TransactionDto> getTransactions(String accountNumber) {
        validateAccountExists(accountNumber);

        List<Transaction> transactions = transactionRepository.findByOwnAccountNumber(accountNumber);
        return transactionMapper.toDtoList(transactions);
    }

    /**
     * Calculates the net daily sum of transactions for the given account and date.
     * Credits (CRDT) are added, debits (DBIT) are subtracted.
     * Same concurrency considerations as getTransactions() apply here.
     */
    @Transactional(readOnly = true)
    public DailySummaryDto getDailySummary(String accountNumber, LocalDate date) {
        validateAccountExists(accountNumber);

        BigDecimal totalAmount = transactionRepository.calculateDailySum(accountNumber, date);

        DailySummaryDto summary = new DailySummaryDto();
        summary.setAccountNumber(accountNumber);
        summary.setDate(date);
        summary.setTotalAmount(totalAmount);
        return summary;
    }

    private void validateAccountExists(String accountNumber) {
        if (!transactionRepository.existsByOwnAccountNumber(accountNumber)) {
            throw new AccountNotFoundException(accountNumber);
        }
    }
}
