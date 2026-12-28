# DCIT201 Assignment 1 - Java

## Student details
- **Full name:** [Ewura Efua Besima Turkson]
- **Student ID:** [22457900]
- **Public GitHub repository:** https://github.com/[Efua-turks]/dcit201-assignment1-java-[22457900]
## Java version
Use Java 17 or later. There are no package statements. Compile and run each question from inside its own folder.

## Question 1 - Encapsulation (Mobile Money Wallet)

### How to run
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Camille: true
Withdrawal larger than balance: false
Withdrawal breaking daily limit: false
Change PIN: true
Withdrawal using new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

Final wallets:
Camille Sinclair (024****567): GHS 2400.00
Isabella Monroe (055****543): GHS 1000.00
Camille transactions: 4
Isabella transactions: 1
```

### Explanation
The class has no `setBalance()` because allowing outside code to set the balance directly would bypass the wallet's deposit, withdrawal and transfer rules. It has no `getPin()` because a PIN is secret authentication information and should not be exposed. If `balance` were public, any code could change it to an unrealistic value, including a negative balance or an amount that was never deposited. Keeping the fields private and using controlled methods protects the wallet's data.

## Question 2 - Inheritance (Transport Fares)

### How to run
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 21.00

Reg: GW-2222-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.00

Reg: AS-3333-26 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 60.00

Reg: GT-4444-26 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 120.00
```

### Class hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Explanation
`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method cannot be overridden by a subclass. Attempting to add an overriding method with the same signature in `Taxi` produces a compiler error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

This restriction ensures that subclasses cannot change the registration-number method's behaviour.

## Question 3 - Polymorphism (Staff Payroll)

### How to run
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```text
ID: ST001 | Name: Honey Rose | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Theodore Sinclair | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Janine Teagues | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Gregory Eddie | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 13075.00
10% bonus for Honey Rose: GHS 500.00
15% bonus for Honey Rose: GHS 750.00

Employee descriptions:
Honey Rose is on a fixed amount.
Theodore Sinclair worked 170.0 hours.
Janine Teagues sold GHS 10000.00.
Gregory Eddie is on a fixed amount.
```

### Explanation
Compile-time polymorphism is shown by the two overloaded `calculateBonus()` methods: one accepts an `Employee`, while the other accepts an `Employee` and a percentage. The compiler chooses the method based on the arguments supplied.

Run-time polymorphism is shown by overriding `calculatePay()` and `getRole()` in subclasses. Although the array is declared as `Employee[]`, each element refers to an actual object such as `HourlyEmployee` or `Intern`. Java uses the actual object's overridden method at run time, so each employee displays the correct role and pay.

## Question 4 - Abstraction (Student Notification Service)

### How to run
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```text
Sending notifications:
SMS to 0241234567 | Message: Your registration has been co... | Cost: GHS 0.05
Email to student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.00
Push notification to tok_123456789 | Message: You have a new message. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
SMS to 0559876543 | Message: This is a long SMS message. Th... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

Scheduling valid notifications:
SMS to 0241234567 scheduled for 2026-12-27 09:00
Email to student@example.com scheduled for 2026-12-27 09:00
SMS to 0559876543 scheduled for 2026-12-27 09:00
```

### Explanation
Trying to create an object directly from the abstract `Notification` class, for example `new Notification("0241234567", "Hello")`, produces a compiler error similar to:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it provides shared data and behaviour for all notification types while requiring each concrete notification class to implement its own channel, recipient validation and cost.

`Schedulable` is an interface because it describes a capability: a notification type that can be scheduled must provide a `schedule()` method. SMS and email implement this capability, while push notifications do not.

## AI tool declaration
I used ChatGPT and Clauge (AI tools) to help me understand the assignment requirements, explain Object-Oriented Programming concepts, develop and review code, and prepare test cases and README explanations. I reviewed and tested the code and take responsibility for understanding and explaining the submitted work.

