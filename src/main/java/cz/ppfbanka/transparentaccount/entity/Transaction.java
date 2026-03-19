package cz.ppfbanka.transparentaccount.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transaction")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "trx_id")
    private Long trxId;

    @Column(name = "amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency;

    @Column(name = "id", nullable = false, length = 20)
    private String id;

    @Column(name = "bankref", nullable = false, length = 20)
    private String bankref;

    @Column(name = "transaction_id", nullable = false, length = 20)
    private String transactionId;

    @Column(name = "booking_date")
    private LocalDate bookingDate;

    @Column(name = "posting_date", nullable = false)
    private LocalDate postingDate;

    @Column(name = "credit_debit_indicator", length = 4)
    private String creditDebitIndicator;

    @Column(name = "own_account_number", length = 20)
    private String ownAccountNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "counter_party_account", nullable = false)
    private Account counterPartyAccount;

    @Column(name = "detail1", length = 50)
    private String detail1;

    @Column(name = "detail2", length = 50)
    private String detail2;

    @Column(name = "detail3", length = 50)
    private String detail3;

    @Column(name = "detail4", length = 50)
    private String detail4;

    @Column(name = "product_bank_ref", length = 50)
    private String productBankRef;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_type", nullable = false)
    private TransactionType transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "statement", nullable = false)
    private Statement statement;

    @Column(name = "constant_symbol", length = 10)
    private String constantSymbol;

    @Column(name = "specific_symbol", length = 10)
    private String specificSymbol;

    @Column(name = "variable_symbol", length = 10)
    private String variableSymbol;
}
