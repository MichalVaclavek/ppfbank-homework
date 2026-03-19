# PPF Banka - Transparent Account Microservice

Backendová mikroslužba, která poskytuje REST API pro zobrazení transakcí transparentního účtu.

## Technologie

- **Java 21**
- **Spring Boot 3.2.5**
- **Spring Data JPA** - persistence vrstva
- **H2 Database** - in-memory databáze (pro vývoj a testování)
- **MapStruct** - mapování entit na DTO
- **Lombok** - redukce boilerplate kódu
- **Bean Validation** - validace vstupních parametrů

## Struktura projektu

```
src/main/java/cz/ppfbanka/transparentaccount/
├── TransparentAccountApplication.java   # Hlavní třída
├── controller/
│   └── TransactionController.java       # REST controller
├── dto/                                 # Data Transfer Objects
│   ├── AmountDto.java
│   ├── CounterPartyAccountDto.java
│   ├── DailySummaryDto.java
│   ├── DetailsDto.java
│   └── TransactionDto.java
├── entity/                              # JPA entity
│   ├── Account.java
│   ├── Statement.java
│   ├── Transaction.java
│   └── TransactionType.java
├── exception/                           # Zpracování chyb
│   ├── AccountNotFoundException.java
│   └── GlobalExceptionHandler.java
├── mapper/
│   └── TransactionMapper.java           # MapStruct mapper
├── repository/
│   └── TransactionRepository.java       # Spring Data JPA
└── service/
    └── TransactionService.java          # Business logika
```

## Spuštění aplikace

### Předpoklady

- Java 21 (JDK)
- Maven 3.8+

### Sestavení a spuštění

```bash
# Sestavení projektu
mvn clean package

# Spuštění aplikace
mvn spring-boot:run
```

Aplikace se spustí na `http://localhost:8080`.

Při startu se automaticky vytvoří H2 in-memory databáze a naplní se vzorovými daty
(soubory `schema.sql` a `data.sql` v `src/main/resources`).

### H2 Console

Pro prohlížení dat v databázi je dostupná H2 konzole na:

```
http://localhost:8080/h2-console
```

Parametry připojení:
- JDBC URL: `jdbc:h2:mem:transparentdb`
- Username: `sa`
- Password: *(prázdné)*

## REST API

### 1. Seznam transakcí účtu

```
GET /accounts/{accountNumber}/transactions
```

Vrací seznam všech transakcí pro daný transparentní účet.

**Příklad:**
```bash
curl http://localhost:8080/accounts/2002222222/transactions
```

**Odpověď:** `200 OK`
```json
[
  {
    "amount": {
      "currency": "CZK",
      "value": 1500.00
    },
    "bankref": "PS221019SO314822",
    "bookingDate": "2022-10-19",
    "counterPartyAccount": {
      "accountName": "PPF BANKA A.S.",
      "accountNumber": "0000009504010019",
      "bankCode": "6000"
    },
    "creditDebitIndicator": "CRDT",
    "details": {
      "detail1": "Posílám peníze"
    },
    "id": "20221019:0000000219",
    "ownAccountNumber": "2002222222",
    "postingDate": "2022-10-19",
    "transactionId": "4831716",
    "transactionType": "DPO",
    "transactionTypeCode": 1012209,
    "variableSymbol": "12"
  }
]
```

### 2. Denní souhrn transakcí

```
GET /accounts/{accountNumber}/transactions/daily-summary?date={yyyy-MM-dd}
```

Vrací součet všech transakcí pro daný účet za vybraný den.
Příjmy (CRDT) se přičítají, výdaje (DBIT) se odčítají.

**Příklad:**
```bash
curl "http://localhost:8080/accounts/2002222222/transactions/daily-summary?date=2022-10-19"
```

**Odpověď:** `200 OK`
```json
{
  "accountNumber": "2002222222",
  "date": "2022-10-19",
  "totalAmount": 5499.00
}
```

### Chybové odpovědi

| HTTP kód | Situace |
|----------|---------|
| `400`    | Neplatný formát čísla účtu nebo data |
| `404`    | Účet nebyl nalezen |
| `500`    | Neočekávaná chyba serveru |

## Spuštění testů

```bash
mvn test
```

Integrační testy ověřují:
- Vrácení všech transakcí pro existující účet
- Správnou strukturu JSON odpovědi (amount, counterPartyAccount, details, statement, symboly)
- Denní souhrn s čistě kreditními transakcemi
- Denní souhrn se smíšenými CRDT/DBIT transakcemi
- Nulový souhrn pro den bez transakcí
- HTTP 404 pro neexistující účet
- HTTP 400 pro neplatné vstupní parametry
