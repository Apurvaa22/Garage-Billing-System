import java.io.FileNotFoundException;
import java.util.Scanner;


public class GarageBillingApp {
    public static void main(String[] args) throws FileNotFoundException
    {
       GarageService garageService = new GarageService();
       Scanner sc = new Scanner(System.in);
        System.out.println("-----------Bharti car service center------------ ");
       while(true)
       {
           System.out.println("1.Add Customer");
           System.out.println("2.Available services ");
           System.out.println("3.Exit");
           System.out.println("Enter your choice ");
           int choice=sc.nextInt();
           switch(choice)
           {
               case 1:
                   System.out.println("Enter Customer Name:");
                   String name=sc.next();
                   System.out.println("Enter phone no:");
                   String phone=sc.next();
                   System.out.println("Enter car no:");
                   String car=sc.next();
                   System.out.println("Enter car model:");
                   String model = sc.next();
                   garageService.addCustomer(name,phone,car,model);
                   break;
               case 2:
                   System.out.println("Enter the car no:");
                   String carNo=sc.next();
                   garageService.createInvoice(carNo);
                   break;
               case 3:
                   System.out.println("Exiting.......Thank you!");
                   sc.close();
                   return;
               default :
                   System.out.println("Invalid choice");
           }
       }

    }
}
