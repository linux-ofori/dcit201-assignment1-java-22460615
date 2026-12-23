# dcit201-assignment1-java-22460615

a.Ofori Linux Obrimpong - 22460615
b.https://github.com/linux-ofori/dcit201-assignment1-java-22460615.git

Question 1: Encapsulation
HOW TO RUN:
I opened the WalletTest.java file and clicked the run button on the toolbar.

COPY OF THE OUTPUT:
C:\Users\Obrepong\.jdks\openjdk-27.0.1.1\bin\java.exe "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\java\lib\idea_rt.jar=56228" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\Obrepong\OneDrive\Documents\201\dcit201-assignment1-java-22460615\out\production\q1-encapsulation WalletTest
Valid deposit: true
Invalid deposit: false
Wrong pin withdrawal: false
Successful withdrawal: true
Transfer between wallets: true
Withdrawal larger than balance: false
Withdrawal that breaks the daily limit: false
Changing pin for wallet 2: true
Invalid phone number caught: Phone number must be ten digits starting with a zero

----Wallet 1----
Kwame Anto(024****753): GHS 6400.0

----Wallet 2----
Yusif Amhad(050****336): GHS 400.0

Process finished with exit code 0


ANSWER TO THE README QUESTION:
There is no setBalance method because the balance should not be changed directly by the user or other classes.
It also does not have getPin method because the Pin is confidential and must not be exposed to other classes which can cause unauthorized access to a user's pin.
If the balance was declared public, any other class would be able to access it directly and be able to modify it without the wallet's validation rules.Therefore, anyone could change the balance without depositing or withdrawing money.


AI was used to explain the use of (.matches) and the function of the try and catch keywords.


Question 2: Inheritance
COPY OF OUTPUT:
Reg: GR-1234-24 | Capacity: 15

Fare for 20km: GHS50.0

Reg: GR-2345-24 | Capacity: 18 | Route: Madina - Circle

Fare for 20km: GHS26.0

Reg: GR-3456-24 | Capacity: 4 | A/C: Yes

Fare for 20km: GHS40.8

Reg: GR-4567-24 | Capacity: 45 | Company: VIP Jetour

Fare for 20km: GHS80.0

Reg: GR-5678-24 | Capacity: 40 | Company: STC | Has WIFI: Yes

Fare for 20km: GHS135.0

ANSWER TO README QUESTION
        Vehicle
    /    |    \
    /    |     \
Trotro  Taxi  IntercityBus
                    |
                    |
                VipBus

Compilation Error message:
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final

This was received because in the super class Vehicle, registrationNumber is declared final and therfore can not be inherited and overridden by its subclasses.


Question 3: Polymorphism
COPY OF OUTPUT:

C:\Users\Obrepong\.jdks\openjdk-27.0.1.1\bin\java.exe "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\java\lib\idea_rt.jar=50949" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\Obrepong\OneDrive\Documents\201\dcit201-assignment1-java-22460615\out\production\q3-polymorphism PayrollTest
===== EMPLOYEE DETAILS =====
Staff Id: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.0
Staff Id: EMP002 | Name: Kwame Asare | Role: Hourly | Pay: GHS 3800.0
Staff Id: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 8003.0
Staff Id: EMP004 | Name: Kofi Mensah | Role: Intern | Pay: GHS 1200.0

===== TOTAL PAYROLL =====
Total Payroll: GHS 18003.00

===== BONUS CALCULATIONS =====
10% Bonus for Ama: GHS 500.00
15% Bonus for Ama: GHS 750.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah is on a fixed amount.
Kwame Asare worked 180.0 hours.
Akosua Boateng sold GHS 2001.0 worth of goods.
Kofi Mensah is on a fixed amount.

Process finished with exit code 0


ANSWER TO README QUESTION:
Compile-time polymorphism is shown through method overloading in the payroll class where the method calculateBonus is repeated with different parameters
Run-time polymorphism is shown through method overriding in most of the subclasses.

Each employee prints the correct role because the array can store objects of subclasses such as Intern and HourlyEmployee since they all inherit from Employee.

Q4 - Abstraction
COPY OF OUTPUT

     SENDING NOTIFICATIONS     
Channel: SMS
Recipient: 0241434567
Message: Hello! Dear customer.
Cost: 0.0
------------------------
Channel: SMS
Recipient: 0551234567
Message: Dear customer, your payment ha...
Cost: 0.05
------------------------
Channel: Email
Recipient: ama@gmail.com
Message: Welcome! Your account has been...
Cost: 0.0
------------------------
Channel: Push Notification
Recipient: tok_12345678
Message: You have a new notification.
Cost: 0.0
------------------------
Recipient is invalid
------------------------
Total notification cost: GHS 0.05
SCHEDULING NOTIFICATIONS    
SMS Notification is scheduled for 2026-12-25 10:00
SMS Notification is scheduled for 2026-12-25 10:00
Email Notification scheduled for 2026-12-25 10:00

ANSWER TO README QUESTION
COMPILER ERROR: java: Notification is abstract; cannot be instantiated
This error occurs because Notification was declared as an abstract class and abstract classes cannot be used to create objects directly.