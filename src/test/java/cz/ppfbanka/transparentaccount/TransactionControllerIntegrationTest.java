package cz.ppfbanka.transparentaccount;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TransactionControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // ==================== GET /accounts/{accountNumber}/transactions ====================

    @Test
    @DisplayName("GET transactions - should return all 5 transactions for account 2002222222")
    void getTransactions_shouldReturnAllTransactions() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(5)));
    }

    @Test
    @DisplayName("GET transactions - should return correct data for first transaction")
    void getTransactions_shouldReturnCorrectTransactionData() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].amount.currency", is("CZK")))
                .andExpect(jsonPath("$[0].amount.value", is(1500.0)))
                .andExpect(jsonPath("$[0].bankref", is("PS221019SO314822")))
                .andExpect(jsonPath("$[0].bookingDate", is("2022-10-19")))
                .andExpect(jsonPath("$[0].creditDebitIndicator", is("CRDT")))
                .andExpect(jsonPath("$[0].ownAccountNumber", is("2002222222")))
                .andExpect(jsonPath("$[0].postingDate", is("2022-10-19")))
                .andExpect(jsonPath("$[0].transactionId", is("4831716")))
                .andExpect(jsonPath("$[0].id", is("20221019:0000000219")))
                .andExpect(jsonPath("$[0].transactionType", is("DPO")))
                .andExpect(jsonPath("$[0].transactionTypeCode", is(1012209)));
    }

    @Test
    @DisplayName("GET transactions - should return correct counter party account")
    void getTransactions_shouldReturnCorrectCounterPartyAccount() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].counterPartyAccount.accountName", is("PPF BANKA A.S.")))
                .andExpect(jsonPath("$[0].counterPartyAccount.accountNumber", is("0000009504010019")))
                .andExpect(jsonPath("$[0].counterPartyAccount.bankCode", is("6000")));
    }

    @Test
    @DisplayName("GET transactions - should return correct details")
    void getTransactions_shouldReturnCorrectDetails() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].details.detail1").value("Posílám peníze"));
    }

    @Test
    @DisplayName("GET transactions - should return correct statement info")
    void getTransactions_shouldReturnCorrectStatementInfo() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].statementNumber", is("196")))
                .andExpect(jsonPath("$[0].statementPeriod", is("2022")));
    }

    @Test
    @DisplayName("GET transactions - should return correct symbols")
    void getTransactions_shouldReturnCorrectSymbols() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].specificSymbol", is("12")))
                .andExpect(jsonPath("$[0].variableSymbol", is("12")));
    }

    @Test
    @DisplayName("GET transactions - should include DBIT transaction")
    void getTransactions_shouldIncludeDebitTransaction() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[4].creditDebitIndicator", is("DBIT")))
                .andExpect(jsonPath("$[4].amount.value", is(1594.0)))
                .andExpect(jsonPath("$[4].details.detail1").value("Platba elektřiny"));
    }

    @Test
    @DisplayName("GET transactions - should return 404 for non-existent account")
    void getTransactions_shouldReturn404ForNonExistentAccount() throws Exception {
        mockMvc.perform(get("/accounts/9999999999/transactions"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", is("Account not found: 9999999999")));
    }

    @Test
    @DisplayName("GET transactions - should return 400 for invalid account number format")
    void getTransactions_shouldReturn400ForInvalidAccountNumber() throws Exception {
        mockMvc.perform(get("/accounts/abc/transactions"))
                .andExpect(status().isBadRequest());
    }

    // ==================== GET /accounts/{accountNumber}/transactions/daily-summary ====================

    @Test
    @DisplayName("GET daily summary - should return net sum for 2022-10-19 (all credits)")
    void getDailySummary_shouldReturnCorrectSumForDay19() throws Exception {
        // 2022-10-19: 1500 (CRDT) + 1999 (CRDT) + 2000 (CRDT) = 5499
        mockMvc.perform(get("/accounts/2002222222/transactions/daily-summary")
                        .param("date", "2022-10-19"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.accountNumber", is("2002222222")))
                .andExpect(jsonPath("$.date", is("2022-10-19")))
                .andExpect(jsonPath("$.totalAmount", is(5499.0)));
    }

    @Test
    @DisplayName("GET daily summary - should return net sum for 2022-10-18 (mixed CRDT/DBIT)")
    void getDailySummary_shouldReturnCorrectNetSumForDay18() throws Exception {
        // 2022-10-18: 100 (CRDT) - 1594 (DBIT) = -1494
        mockMvc.perform(get("/accounts/2002222222/transactions/daily-summary")
                        .param("date", "2022-10-18"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber", is("2002222222")))
                .andExpect(jsonPath("$.date", is("2022-10-18")))
                .andExpect(jsonPath("$.totalAmount", is(-1494.0)));
    }

    @Test
    @DisplayName("GET daily summary - should return zero for date with no transactions")
    void getDailySummary_shouldReturnZeroForDateWithNoTransactions() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions/daily-summary")
                        .param("date", "2023-01-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalAmount", is(0)));
    }

    @Test
    @DisplayName("GET daily summary - should return 404 for non-existent account")
    void getDailySummary_shouldReturn404ForNonExistentAccount() throws Exception {
        mockMvc.perform(get("/accounts/9999999999/transactions/daily-summary")
                        .param("date", "2022-10-19"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET daily summary - should return 400 for missing date parameter")
    void getDailySummary_shouldReturn400ForMissingDate() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions/daily-summary"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET daily summary - should return 400 for invalid date format")
    void getDailySummary_shouldReturn400ForInvalidDateFormat() throws Exception {
        mockMvc.perform(get("/accounts/2002222222/transactions/daily-summary")
                        .param("date", "not-a-date"))
                .andExpect(status().isBadRequest());
    }
}
