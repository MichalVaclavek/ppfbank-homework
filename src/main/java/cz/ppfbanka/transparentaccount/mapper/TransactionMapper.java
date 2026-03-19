package cz.ppfbanka.transparentaccount.mapper;

import cz.ppfbanka.transparentaccount.dto.AmountDto;
import cz.ppfbanka.transparentaccount.dto.CounterPartyAccountDto;
import cz.ppfbanka.transparentaccount.dto.DetailsDto;
import cz.ppfbanka.transparentaccount.dto.TransactionDto;
import cz.ppfbanka.transparentaccount.entity.Account;
import cz.ppfbanka.transparentaccount.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(target = "amount", expression = "java(mapAmount(transaction))")
    @Mapping(target = "counterPartyAccount", expression = "java(mapCounterPartyAccount(transaction.getCounterPartyAccount()))")
    @Mapping(target = "details", expression = "java(mapDetails(transaction))")
    @Mapping(target = "id", source = "id")
    @Mapping(target = "bankref", source = "bankref")
    @Mapping(target = "bookingDate", source = "bookingDate")
    @Mapping(target = "creditDebitIndicator", source = "creditDebitIndicator")
    @Mapping(target = "ownAccountNumber", source = "ownAccountNumber")
    @Mapping(target = "postingDate", source = "postingDate")
    @Mapping(target = "productBankRef", source = "productBankRef")
    @Mapping(target = "constantSymbol", source = "constantSymbol")
    @Mapping(target = "specificSymbol", source = "specificSymbol")
    @Mapping(target = "variableSymbol", source = "variableSymbol")
    @Mapping(target = "transactionId", source = "transactionId")
    @Mapping(target = "statementNumber", source = "statement.number")
    @Mapping(target = "statementPeriod", source = "statement.period")
    @Mapping(target = "transactionType", source = "transactionType.type")
    @Mapping(target = "transactionTypeCode", source = "transactionType.code")
    TransactionDto toDto(Transaction transaction);

    List<TransactionDto> toDtoList(List<Transaction> transactions);

    default AmountDto mapAmount(Transaction transaction) {
        return AmountDto.builder()
                .currency(transaction.getCurrency())
                .value(transaction.getAmount())
                .build();
    }

    default CounterPartyAccountDto mapCounterPartyAccount(Account account) {
        return CounterPartyAccountDto.builder()
                .accountName(account.getName())
                .accountNumber(account.getNumber())
                .bankCode(account.getCode())
                .build();
    }

    default DetailsDto mapDetails(Transaction transaction) {
        String d1 = transaction.getDetail1();
        String d2 = transaction.getDetail2();
        String d3 = transaction.getDetail3();
        String d4 = transaction.getDetail4();

        if (d1 == null && d2 == null && d3 == null && d4 == null) {
            return null;
        }

        return DetailsDto.builder()
                .detail1(d1)
                .detail2(d2)
                .detail3(d3)
                .detail4(d4)
                .build();
    }
}
