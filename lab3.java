

/*
Java 24/10/2026

Develop a Java program to create an abstract class Energy Source with members Source ID, Source Name, and Energy Generated (in kWh). 
Include an abstract method calculate Efficiency(). 
Derive the classes Solar Energy and Wind Energy from Energy Source and implement the method based on the following criteria: 
For Solar Energy, efficiency is calculated as (Energy Generated / 5000) × 100. For Wind Energy, efficiency is calculated as (Energy Generated / 8000) × 100. 
Display source details and efficiency percentage. 
Demonstrate dynamic method dispatch using an Energy Source reference.


Develop a Java program to create an interface Parking Charge containing the methods calculate Charge() and display Parking Details(). 
Create a class Vehicle Parking with members Vehicle Number, Vehicle Type, and Parking Hours. 
Derive the classes Two Wheeler and Four Wheeler from Vehicle Parking and implement the interface. 
Calculate the parking charge as follows: For Two Wheeler, charge Rs. 20 per hour for the first two hours and Rs. 10 per hour for each additional hour. 
For Four Wheeler, charge Rs. 50 per hour for the first two hours and Rs. 30 per hour for each additional hour. 
Display vehicle details and total parking charge. 
Demonstrate runtime polymorphism using a Parking Charge reference.


Practice Programs
Create a class Course with a constructor that accepts the course name and a method displayInfo(). Derive OnlineCourse with an additional member platformName. Invoke the parent constructor using super(courseName) and override displayInfo() to display both course and platform information.

Develop a Java program with an interface Payment containing a method pay(double amount). Implement the interface in UPIPayment and CardPayment classes. Accept an amount and display the payment method and amount paid.
*/

abstract class EnergySource {
    int sourceID;
    String sourceName;
    double energy;

    EnergySource (int sourceID, String sourceName, double energy) {
        this.sourceID = sourceID;
        this.sourceName = sourceName;
        this.energy = energy;
    }

    void display () {
        System.out.println("ID :" + sourceID);
        System.out.println("Name :" + sourceName);
        System.out.println("Energy :" + energy);
    }



    
}