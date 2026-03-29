# ATM Management System (Spring Boot)

## Features
- Create Account
- Check Balance
- Deposit
- Withdraw

## Run
1. Import as Maven project
2. Update DB credentials
3. Run AtmApplication

## APIs
POST /atm/create
GET /atm/balance/{id}
PUT /atm/deposit/{id}?amount=500
PUT /atm/withdraw/{id}?amount=300
