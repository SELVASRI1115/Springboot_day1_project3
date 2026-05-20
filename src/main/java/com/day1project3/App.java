package com.day1project3;

public class App 
{
    public static void main( String[] args )
    {
   // Create Users 
   User u1 = new User(101, "Selvasri", "selva@gmail.com");
  User u2 = new User(102, "Arun", "arun@gmail.com"); 
  
  // Create Tickets
   Ticket t1 = new Ticket( 1, "Login Issue", "Unable to login into system", "Open", u1 );
    Ticket t2 = new Ticket( 2, "Payment Error", "Payment gateway not working", "In Progress", u2 ); 
    Ticket t3 = new Ticket( 3, "Page Loading Slow", "Dashboard loading takes more time", "Closed", u1 ); 
    
    // Display Ticket Details 
    System.out.println("===== Ticket 1 ====="); 
    t1.displayDetails(); 
    System.out.println("\n===== Ticket 2 =====");
     t2.displayDetails(); 
     System.out.println("\n===== Ticket 3 ====="); 
     t3.displayDetails();  
    }
}
