-- This is the table to inset the data of the new customer into the bank server
CREATE TABLE create_new_account (
    acc_no BIGINT PRIMARY KEY,
    balance DOUBLE DEFAULT 0,
    date_of_creation DATE DEFAULT (CURDATE()),
    name VARCHAR(50) NOT NULL,
    phoneNumber VARCHAR(10) NOT NULL,
    pin INT NOT NULL
);

-- The next table is to insert the data of the particular loan of that particular customer
   CREATE TABLE loansection (
       loan_id INT AUTO_INCREMENT PRIMARY KEY,
       acc_no BIGINT,
       name VARCHAR(100),
       loan_type VARCHAR(50),
       loan_amount DOUBLE,
       interest_rate DOUBLE DEFAULT 12,
       duration INT,
       loan_status VARCHAR(20),
       emi DOUBLE,
       FOREIGN KEY (acc_no) REFERENCES bank_account(acc_no)
   );

-- The last table is to show the transaction of the particular customer and store the value in the original account
CREATE TABLE transactions (
       txn_id INT AUTO_INCREMENT PRIMARY KEY,
       acc_no BIGINT NOT NULL,
       txn_type ENUM('Deposit','Withdraw','Transfer') NOT NULL,
       amount DOUBLE NOT NULL,
       balance_after DOUBLE NOT NULL,
       txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
       FOREIGN KEY (acc_no) REFERENCES bank_account(acc_no)
   );