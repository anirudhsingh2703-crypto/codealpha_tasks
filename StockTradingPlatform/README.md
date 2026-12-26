# Stock Trading Platform

A console-based Java simulation of a basic stock trading environment. It uses fictional/demo market prices and does not connect to a real exchange.

## Features

- Displays a small list of sample stocks and their prices.
- Allows an investor to buy and sell shares.
- Checks available cash before purchases and owned quantity before sales.
- Tracks cash balance, share holdings, portfolio value, and total account value.
- Records transaction history with date and time.
- Simulates market price movement between -5% and +5%.
- Uses OOP through `Stock`, `User`, and `Transaction` classes.

## Starting balance

Each new run starts with a demo cash balance of Rs. 100,000.

## Run

```bash
javac *.java
java Main
```

## Important note

This is an educational simulation only. Stock names and prices are sample data, not live market information or investment recommendations.
