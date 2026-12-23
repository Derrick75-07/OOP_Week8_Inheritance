# OOP_Week8_Inheritance

Inheritance lab: a guided Person and Customer example, and an event ticket exercise.

## Running the project

The project uses Java 21 and Maven. Open it in IntelliJ IDEA, then run `demo.CustomerTest` for Part 1 and `tickets.Main` for Part 2.

## Part 1: Person and Customer (`demo` package)

`Customer` extends `Person`. Run `CustomerTest` to see both ways of building a `Customer`:

```text
Customer{person=Person{name='Paul L', address='1 High Street', phoneNumber='0851234567'}, customerNumber=1001, mailingList=true}
Customer{person=Person{name='Bob Jones', address='2 Low Street', phoneNumber='0867654321'}, customerNumber=1002, mailingList=false}
Bob Jones, 2 Low Street, 0867654321, 1002, false
```

**Which constructor initialises the three inherited `Person` fields?**
The `Person` constructor. `Customer` calls it first using `super(name, address, phoneNumber)`, then sets `customerNumber` and `mailingList` itself.

**Why does `second.setName("Bob Jones")` work when `Customer` has no `setName()`?**
`setName()` is a public method in `Person`, and `Customer` inherits it. The `name` field is private, so `Customer` changes it through the inherited setter.

**What is `super.toString()` for in `Customer`?**
It runs the `Person` version of `toString()` to get the name, address and phone number. `Customer` then adds its own two fields, so the `Person` code is not repeated.

## Part 2: Event tickets (`tickets` package)

| Class                                  | Extra member      | `calculatePrice()`                  |
|----------------------------------------|-------------------|-------------------------------------|
| `Ticket`                               | None (superclass) | Base price                          |
| `StudentTicket`                        | `studentId`       | Base price less 20%                 |
| `VIPTicket`                            | `getBenefits()`   | Base price plus €25                 |
| `EarlyBirdTicket` (optional extension) | None              | Base price less €10, never below €0 |

Run `tickets.Main` to print the prices:

```text
Event: Summer Concert
Standard Ticket - Alice: €50.00
Student Ticket - Bob: €40.00
VIP Ticket - Charlie: €75.00
Student ID: S12345
Benefits: Priority entry and reserved seating
```

## Price check

| Base price | Standard | Student | VIP  |
|------------|----------|---------|------|
| €50        | €50      | €40     | €75  |
| €80        | €80      | €64     | €105 |

For `EarlyBirdTicket`, a €50 base price becomes €40 and a €7 base price becomes €0.

## Constructor order

**Which constructor initialises the common fields, and which initialises `studentId`?**
The `Ticket` constructor initialises `eventName`, `holderName` and `basePrice`. It is called by `super(...)` on the first line of the `StudentTicket` constructor. When it finishes, the `StudentTicket` constructor initialises `studentId`.

## Design question

**Does the hierarchy easily support a VIP ticket with a student discount?**
No. A Java class can extend only one class, so a ticket cannot be both a `StudentTicket` and a `VIPTicket`. A new `StudentVIPTicket` class would have to repeat one of the price rules, and every new combination would need another class. This shows that inheritance is not a good fit for features that can be combined. Giving a ticket separate discount and extra objects (composition) would be more flexible.
