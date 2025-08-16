import java.util.Scanner;

public class Destination extends Message {

    private String selectedDestination = "";

    public void selectDestination() {

        Scanner number = new Scanner(System.in);

        while (true) {
        System.out.println("What's your destiny:");
        int destiny = number.nextInt();

        switch (destiny) {

               case 1:   selectedDestination = "Curitiba";
                         System.out.println("The time of out is: 18:45 hrs");
                         break;

                case 2: selectedDestination = "Toledo";
                        System.out.println("You selected Toledo");
                        System.out.println("The time of out is: 19:30 hrs");
                        break;

                case 3: selectedDestination = "Cascavel";
                        System.out.println("The time of out is: 20:00 hrs");
                        break;

                case 4: selectedDestination = "Santa Catalina"; break;
                case 5: selectedDestination = "Foz do Iguaçu"; break;
                case 6: selectedDestination = "São Paulo"; break;
                case 7: selectedDestination = "Porto Alegre"; break;
                case 8: selectedDestination = "Itajaí"; break;

                            default: selectedDestination = "Error!!!!! ";
                            System.out.println("You selected an invalid option, please try again");



        }
        if (!selectedDestination.equals("Error!!!!! ")) {
            System.out.println("You selected: " + selectedDestination);
            break; // Exit the loop if a valid destination is selected
        }
        }


    }

    public String getSelectedDestination() {
        return selectedDestination;
    }

}
