import java.util.Scanner;

public class Customer  {

    public void dataCustomer(String selectedDestination) {

        Scanner IntroData = new Scanner(System.in);
        System.out.println("What's your name:");
        String name = IntroData.nextLine();

        System.out.println("What's your ID:");
        String numberID = IntroData.nextLine();

        System.out.println("What's your email:");
        String email = IntroData.nextLine();

        System.out.println("Dear customer: " + name +
                           "\nYour ID is: " + numberID +
                           "\nyour Destination is for: " + selectedDestination +
                           "\nand your ticket was send to the email: " + email );

        System.out.println("********************************************" +
                           "\nThank you for choosing Orbit Express!" +
                           "\n********************************************");

    }

}

