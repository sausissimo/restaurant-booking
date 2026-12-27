# A basic restaurant booking system
Works through ReservationService class,\
which handles correct parsing of Reservation objects into a local in-memory repository (an ArrayList).\
The service uses dependency injection for choosing the options to use to notify a person who has been booked.

- Command to build and run (PowerShell): `mvn clean package ; java -jar .\target\restaurant-booking-1.0-SNAPSHOT.jar`.

***
- NoUniqueBeanNotificationException can be caused by creating duplicating beans\
(sometimes by declaring parent class or interface without specifying the child).\
Can be fixed by specifying the child or creating beans with same type but **different names**.
