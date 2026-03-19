-- Sample data matching ta-2002222222-transactions-response.json

-- Transaction type: DPO
INSERT INTO transaction_type (trx_type_id, type, code) VALUES (1, 'DPO', 1012209);
INSERT INTO transaction_type (trx_type_id, type, code) VALUES (2, 'DPO', 0);

-- Statements
INSERT INTO statement (statement_id, number, period, description) VALUES (1, '196', '2022', NULL);
INSERT INTO statement (statement_id, number, period, description) VALUES (2, '195', '2022', NULL);

-- Counter party accounts
INSERT INTO account (account_id, name, number, code) VALUES (1, 'PPF BANKA A.S.', '0000009504010019', '6000');
INSERT INTO account (account_id, name, number, code) VALUES (2, 'PPF BANKA A.S.', '0000009505020008', '6000');
INSERT INTO account (account_id, name, number, code) VALUES (3, 'PPF BANKA A.S.', '0000009503010009', '6000');

-- Transactions for account 2002222222
-- Transaction 1: 1500 CZK CRDT, 2022-10-19
INSERT INTO transaction (trx_id, amount, currency, id, bankref, transaction_id, booking_date, posting_date,
                         credit_debit_indicator, own_account_number, counter_party_account,
                         detail1, detail2, detail3, detail4, product_bank_ref,
                         transaction_type, statement, constant_symbol, specific_symbol, variable_symbol)
VALUES (1, 1500.00, 'CZK', '20221019:0000000219', 'PS221019SO314822', '4831716',
        '2022-10-19', '2022-10-19', 'CRDT', '2002222222', 1,
        'Posílám peníze', NULL, NULL, NULL, 'PS221019SO314822',
        1, 1, NULL, '12', '12');

-- Transaction 2: 1999 CZK CRDT, 2022-10-19
INSERT INTO transaction (trx_id, amount, currency, id, bankref, transaction_id, booking_date, posting_date,
                         credit_debit_indicator, own_account_number, counter_party_account,
                         detail1, detail2, detail3, detail4, product_bank_ref,
                         transaction_type, statement, constant_symbol, specific_symbol, variable_symbol)
VALUES (2, 1999.00, 'CZK', '20221019:0000000220', 'PS221019SO314822', '4831701',
        '2022-10-19', '2022-10-19', 'CRDT', '2002222222', 2,
        'Trvalý příkaz 8', NULL, NULL, NULL, 'PS221019SO314822',
        2, 1, NULL, '12', '12');

-- Transaction 3: 2000 CZK CRDT, 2022-10-19
INSERT INTO transaction (trx_id, amount, currency, id, bankref, transaction_id, booking_date, posting_date,
                         credit_debit_indicator, own_account_number, counter_party_account,
                         detail1, detail2, detail3, detail4, product_bank_ref,
                         transaction_type, statement, constant_symbol, specific_symbol, variable_symbol)
VALUES (3, 2000.00, 'CZK', '20221019:0000000221', 'PS221019SO314823', '4831700',
        '2022-10-19', '2022-10-19', 'CRDT', '2002222222', 3,
        'Na dárky', NULL, NULL, NULL, 'PS221019SO314823',
        1, 1, NULL, '61', '61');

-- Transaction 4: 100 CZK CRDT, 2022-10-18
INSERT INTO transaction (trx_id, amount, currency, id, bankref, transaction_id, booking_date, posting_date,
                         credit_debit_indicator, own_account_number, counter_party_account,
                         detail1, detail2, detail3, detail4, product_bank_ref,
                         transaction_type, statement, constant_symbol, specific_symbol, variable_symbol)
VALUES (4, 100.00, 'CZK', '20221018:0000003607', 'PS221018SO314645', '4831425',
        '2022-10-18', '2022-10-18', 'CRDT', '2002222222', 1,
        'Příspěvek', NULL, NULL, NULL, 'PS221018SO314645',
        1, 2, NULL, '12', '12');

-- Transaction 5: 1594 CZK DBIT, 2022-10-18
INSERT INTO transaction (trx_id, amount, currency, id, bankref, transaction_id, booking_date, posting_date,
                         credit_debit_indicator, own_account_number, counter_party_account,
                         detail1, detail2, detail3, detail4, product_bank_ref,
                         transaction_type, statement, constant_symbol, specific_symbol, variable_symbol)
VALUES (5, 1594.00, 'CZK', '20221018:0000003608', 'PS221018SO314645', '4831381',
        '2022-10-18', '2022-10-18', 'DBIT', '2002222222', 2,
        'Platba elektřiny', NULL, NULL, NULL, 'PS221018SO314645',
        2, 2, NULL, '12', '12');
