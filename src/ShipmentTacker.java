import java.util.ArrayList;
import java.util.Scanner;

public class ShipmentTacker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<shipment> shipments = new ArrayList<>();


        int choice;
        while (true) {

            System.out.print("1. Add Shipment"+"\n"+"2. Update Status"+"\n"+"3. Print Shipments"+"\n"+"4. Exit"+"\n"+"enter your choice: ");
            choice = sc.nextInt();
            System.out.println(" ");
            sc.nextLine();
            if (choice == 4) {
                System.out.println("chose to exit");
                break;
            }
            if (choice > 4 || choice < 1) {
                System.out.println("Invalid choice");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("name: ");
                    String recipient = sc.nextLine();
                    System.out.println("Status should be like transit, delivered, pending");
                    System.out.print("Status: ");
                    String status = sc.nextLine();
                    shipments.add(new shipment(id, recipient, status));
                    System.out.println("Shipment added successfully!");
                    break;
                import java.util.ArrayList;
import java.util.Scanner;

                public class ShipmentTacker {

                    public static void main(String[] args) {
                        Scanner sc = new Scanner(System.in);
                        ArrayList<shipment> shipments = new ArrayList<>();


                        int choice;
                        while (true) {

                            System.out.print("1. Add Shipment"+"\n"+"2. Update Status"+"\n"+"3. Print Shipments"+"\n"+"4. Exit"+"\n"+"enter your choice: ");
                            choice = sc.nextInt();
                            System.out.println(" ");
                            sc.nextLine();
                            if (choice == 4) {
                                System.out.println("chose to exit");
                                break;
                            }
                            if (choice > 4 || choice < 1) {
                                System.out.println("Invalid choice");
                                continue;
                            }

                            switch (choice) {
                                case 1:
                                    System.out.print("id: ");
                                    int id = sc.nextInt();
                                    sc.nextLine();
                                    System.out.print("name: ");
                                    String recipient = sc.nextLine();
                                    System.out.println("Status should be like transit, delivered, pending");
                                    System.out.print("Status: ");
                                    String status = sc.nextLine();
                                    shipments.add(new shipment(id, recipient, status));
                                    System.out.println("Shipment added successfully!");
                                    break;

                                case 2:
                                    System.out.print("Enter Shipment ID to update: ");
                                    int updateId = sc.nextInt();
                                    sc.nextLine();
                                    boolean found = false;
                                    for (shipment s : shipments) {
                                        if (s.getId() == updateId) {
                                            System.out.print("Enter new status: ");
                                            String newStatus = sc.nextLine();
                                            s.setStatus(newStatus);
                                            found = true;
                                            break;
                                        }
                                    }
                                    if (!found) {
                                        System.out.println("Shipment not found!");
                                    }
                                    break;



                            }



                        }
                        sc.close();
                    }
                }





            }



        }
        sc.close();
    }
}