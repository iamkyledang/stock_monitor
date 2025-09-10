
# Real-time Stock Monitoring System

## Overview

This project is a real-time stock monitoring system designed to track and display stock prices from the HOSE and HNX exchanges. It provides live updates, customizable alerts, and multiple viewing modes for monitoring stock performance.

## Features

- 📊 Real-time stock price updates loaded from `stocks.json`.
- 🔔 Customizable alerts for price thresholds.
- 📡 Fetches and aggregates data from both HOSE and HNX exchanges.
- 🕒 Automated updates every 10 seconds.
- 🔄 Multiple stock viewers: Realtime, Ticker, and Alert modes.
- 📝 Modular, extensible Java architecture using the Observer pattern.

## Project Structure

This project follows the standard Maven structure:

```
src/
    main/
        java/com/myproject/      # Java source files
            Main.java
            Stock.java
            StockPrice.java
            StockFeeder.java
            StockViewer.java
            StockAlertView.java
            StockRealtimePriceView.java
            StockTickerView.java
            Logger.java
            PriceFetchManager.java
            PriceFetcher.java
            HosePriceFetchLib.java
            HoseAdapter.java
            HoseData.java
            HnxPriceFetchLib.java
            HnxAdapter.java
            HnxData.java
        resources/
            stocks.json            # Stock price data
target/                      # Compiled files
pom.xml                      # Maven configuration
README.md                    # Documentation
```

> **Note:** Stock price data is loaded from `stocks.json` for flexibility and easy updates.

## Usage

### Prerequisites

- Java 8 or higher
- Maven 3 or higher

Check your versions:

```sh
java -version
mvn -version
```

### Build

To compile and package the project:

```sh
mvn clean package
```

The compiled `.jar` will be available in the `target/` directory.

### Run

To start the real-time stock monitoring system:

```sh
mvn exec:java -Dexec.mainClass=com.myproject.Main
```

Maven will handle dependencies and execution automatically.

## Architecture

- **StockFeeder**: Manages stock price updates and notifies registered viewers using the Observer pattern.
- **StockViewer**: Interface for different viewing modes (Realtime, Ticker, Alert).
- **StockAlertView**: Triggers alerts when stock prices cross defined thresholds.
- **StockRealtimePriceView**: Displays live price updates.
- **StockTickerView**: Shows a scrolling ticker of stock prices.
- **HoseAdapter/HnxAdapter**: Fetch and convert data from respective exchanges.
- **Logger**: Handles logging for alerts and real-time updates.

## License

This project is provided for educational and demonstration purposes.
