package cz.ppfbanka.transparentaccount.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CounterPartyAccountDto {

    private String accountName;
    private String accountNumber;
    private String bankCode;
}
