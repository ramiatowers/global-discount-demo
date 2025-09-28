Customer Cockatoo & Black Friday (Static)

Two tiny Java 17 exercises showing when and how to use static—a chatty cockatoo with a static phrase/constant, and a phone catalog with a global Black Friday discount that applies to every product at once.

What it does
•	Exercise 1 (Cockatoo):
•	Cockatoo.MIN_PEANUTS (static constant = 100)
•	Cockatoo.speak() returns “Cacatúa cacahuete!”
•	Prints: “la cacatúa se llama X, dice ‘…’ y lo mínimo para que se calle son 100 cacahuetes”
•	Exercise 2 (Black Friday for phones):
•	Phone.setGlobalDiscount(0.20) applies -20% to all phones (static field)
•	Shows old vs discounted price for multiple phones
•	EXTRA: Phone.clearGlobalDiscount() resets prices after Black Friday

How to run
•	Java 17+
•	Compile & run:
•	javac -d out src/main/java/com/ramiro/exercises/*.java
•	java -cp out com.ramiro.exercises.Main

Files
•	Cockatoo.java: static constant + static method + instance name
•	Phone.java: base price per phone + global static discount + rounding
•	Main.java: prints the cockatoo line and demonstrates the discount flow

Notes
•	Static = shared by the class (one value for all instances).
•	Discount is validated (0..1). Prices are rounded to 2 decimals for display.