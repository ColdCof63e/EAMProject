# Stock Market Simulation — Java Spring Boot Microservices

> A distributed stock market simulation system built with Java and Spring Boot microservices — implementing Account, Market, and Order services with service-to-service communication, data persistence, and rollback scenario validation.

## 🏗️ What This Project Does

Simulates core stock market operations — account management, market data, and order execution — across three independent microservices. Each service owns its data, exposes a REST API, and communicates with other services through defined contracts.

## 🔧 Microservices Architecture

```
┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│  Account Service │     │  Market Service  │     │  Order Service   │
│                 │     │                 │     │                 │
│ - User accounts │◄───►│ - Stock listings │◄───►│ - Buy/Sell exec │
│ - Balances      │     │ - Price data     │     │ - Order history  │
│ - Auth          │     │ - Market state   │     │ - Rollback logic │
└─────────────────┘     └─────────────────┘     └─────────────────┘
        │                       │                       │
        └───────────────────────┴───────────────────────┘
                        REST API Communication
```

## ⚙️ Tech Stack

- **Java** — core language
- **Spring Boot** — microservices framework
- **RESTful APIs** — service-to-service communication
- **OOP Design Patterns** — clean service architecture
- **Data Persistence** — structured storage per service
- **JUnit** — unit and integration testing

## 🔑 Key Concepts Demonstrated

- **Microservices design** — each service independently deployable with its own data
- **Service-to-service communication** — REST API contracts between Account, Market, and Order services
- **Rollback scenarios** — handling failed transactions and restoring consistent state across services
- **Data consistency** — managing state across distributed services without a shared database
- **OOP principles** — clean separation of concerns, dependency injection, interface-driven design

## 📁 Service Breakdown

**Account Service**
- User registration and authentication
- Balance management (deposit, withdrawal, hold)
- Account history

**Market Service**
- Stock listing and price management
- Market state (open/closed)
- Real-time price simulation

**Order Service**
- Buy and sell order execution
- Order status tracking
- Rollback on insufficient funds or market errors
- Order history per account

## 🎓 Academic Context

Built as part of the **Enterprise Application Modelling** course at Humber College, Toronto (September – December 2025).

---

*Part of my backend and systems portfolio — [github.com/ColdCof63e](https://github.com/ColdCof63e)*
