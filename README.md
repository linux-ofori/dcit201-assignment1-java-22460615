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