# dcit201-assignment1-java-22483364
## Question 1: Encapsulation (Mobile Money Wallet)

I created a simple Mobile Money Wallet using Java. It allows users to deposit, withdraw, transfer money and change their PIN.

**Files:**
- MoMoWallet.java
- WalletTest.java

**How to run:**
javac *.java
java WalletTest
**output**
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
More than balance: false
Over daily limit: false
PIN change: true
Invalid phone caught: Invalid phone number
Ama Mensah (024****567): GHS 10700.00
Kofi Boateng (020****321): GHS 100.00

Process finished with exit code 0

**Why is there no setBalance()?**

To prevent anyone from changing the wallet balance directly. All changes must go through methods that check the transaction rules.

**Why is there no getPin()?**

To protect the owner's PIN from being accessed by other classes.

**What could go wrong if balance were public?**

Anyone could change the balance without permission or proper checks, making the wallet unreliable.

**Conclusion:**

This exercise helped me understand how encapsulation protects data and controls access in Java.

## Question 2: Inheritance (Transport Fares)

I created a transport fare system using Java. It uses inheritance so that trotros, taxis, intercity buses and VIP buses share common code but work out their own details and fares.

**Files:**
- Vehicle.java
- Trotro.java
- Taxi.java
- IntercityBus.java
- VipBus.java
- VehicleTest.java

**How to run:**

```
cd q2-inheritance
javac *.java
java VehicleTest
```

**Class hierarchy:**

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Explanation:**

getRegistrationNumber() is declared final in Vehicle, so Taxi inherits it but cannot override it. This means every vehicle returns its registration number in the same way.

**Output:**

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-8765-24 | Capacity: 40 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Process finished with exit code 0

```
### Question 3: Polymorphism (Staff Payroll)

**How to run:**

Open the q3-polymorphism folder and run `PayrollTest.java`.

**Compile-time Polymorphism:**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an Employee object, while the other accepts an Employee object and a percentage.

**Run-time Polymorphism:**

Run-time polymorphism is demonstrated through method overriding. The `HourlyEmployee`, `CommissionEmployee`, and `Intern` classes override methods inherited from the Employee class, such as `calculatePay()` and `getRole()`.

**Why each employee prints the correct role:**

Although all employees are stored in an `Employee[]` array, Java uses the actual object type when calling overridden methods. This allows each employee to display the correct role and calculate their own pay.

**Program Output:**

===== STAFF PAYROLL =====
EMP001 | Kofi | Salaried | GHS 5000.00
EMP002 | Ama | Hourly | GHS 4375.00
EMP003 | Yaw | Commission | GHS 2500.00
EMP004 | Abena | Intern | GHS 1200.00

Total Payroll: GHS 13075.0

10% Bonus: GHS 500.0
15% Bonus: GHS 750.0

===== STAFF DESCRIPTION =====
Kofi is on a fixed amount.
Ama worked 170.0 hours.
Yaw sold GHS 10000.0
Abena is on a fixed amount.

Process finished with exit code 0
