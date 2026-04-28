# Strategy Pattern - Ticket

## Definition (Strategy Pattern)

The Strategy Pattern is a behavioral design pattern that defines a family of algorithms (strategies), encapsulates each one, and makes them interchangeable behind a common interface. The client can switch strategies at runtime without changing its core logic. This reduces coupling and improves extensibility and maintainability.

## Learning Topic: Ticket

In this example, `Ticket` has a base price and applies different promotion rules such as:

- No discount
- 1/4 discount
- 1/2 discount
- 80% discount

Each discount type is a Strategy (for example: `NoDiscountStrategy`, `QuarterDiscountStrategy`, `HalfDiscountStrategy`, `EightyDiscountStrategy`) and all implement the shared interface `PromotionStrategy`.

### Why do it this way?

- **Easy to extend**: Add a new promotion by creating a new Strategy, without modifying `Ticket`.
- **Flexible behavior**: `Ticket` can switch promotions based on customer, event, or time.
- **Avoid complex if-else**: Removes long condition chains inside `Ticket`.
- **Clear separation of concerns**: Discount logic lives in strategies; `Ticket` focuses on price.

## How to run

Run `Main.java` to see ticket pricing with each Strategy.
