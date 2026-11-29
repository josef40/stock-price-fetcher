# 📊 Stock Price Fetcher

A Spring Boot app that integrates with Finnhub API to fetch and display stock market data.

## 🧬 Architecture
* **Frontend:** HTML, CSS, JavaScript
* **Backend:** Spring Boot 4.1.2

## 🔧 Prerequisites
* `JDK 25+`
* `Maven 3.x`

## 📐 Project Structure
```
stock-price-fetcher/
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── josef/
        │           └── stockpricefetcher/
        │               ├── controller/
        │               │   └── AppController.java
        │               ├── service/
        │               │   └── AppService.java
        │               └── App.java
        └── resources/
            └── static/
                ├── index.html
                ├── script.js
                └── style.css
```

## 🚀 Getting Started
1. Run `App.java`
2. Open **http://localhost:8080**
3. Enter a ticker and click "Get Price"
