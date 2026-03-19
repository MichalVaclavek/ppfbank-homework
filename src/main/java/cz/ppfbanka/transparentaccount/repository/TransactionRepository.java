package cz.ppfbanka.transparentaccount.repository;

import cz.ppfbanka.transparentaccount.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("""
           SELECT t
           FROM Transaction t
                JOIN FETCH t.counterPartyAccount
                JOIN FETCH t.transactionType
                JOIN FETCH t.statement
           WHERE t.ownAccountNumber = :accountNumber
           """)
    List<Transaction> findByOwnAccountNumber(@Param("accountNumber") String accountNumber);

    @Query("""
           SELECT t
           FROM Transaction t
                JOIN FETCH t.counterPartyAccount
                JOIN FETCH t.transactionType
                JOIN FETCH t.statement
           WHERE t.ownAccountNumber = :accountNumber AND t.postingDate = :date
           """)
    List<Transaction> findByOwnAccountNumberAndPostingDate(
            @Param("accountNumber") String accountNumber,
            @Param("date") LocalDate date);

    /**
     * Calculates the net sum of transactions for a given account and date.
     * CRDT (credit) amounts are added, DBIT (debit) amounts are subtracted.
     */
    @Query("""
           SELECT COALESCE(SUM(
            CASE
                WHEN t.creditDebitIndicator = 'CRDT' THEN t.amount
                WHEN t.creditDebitIndicator = 'DBIT' THEN -t.amount
                ELSE t.amount
            END), 0)
           FROM Transaction t
           WHERE t.ownAccountNumber = :accountNumber AND t.postingDate = :date
           """)
    BigDecimal calculateDailySum(
            @Param("accountNumber") String accountNumber,
            @Param("date") LocalDate date);

    boolean existsByOwnAccountNumber(String ownAccountNumber);
}
