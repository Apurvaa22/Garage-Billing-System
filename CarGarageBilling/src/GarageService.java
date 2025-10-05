import java.io.FileNotFoundException;
import java.util.*;

public class GarageService {
    private Map<String,Customer> customersMap;
    private List<Service> availableService;

    public GarageService() throws FileNotFoundException {
        this.customersMap = new HashMap<>();
        this.availableService = new ArrayList<>();
        loadServices();
    }

    public void loadServices()
    {
        availableService.add(new Service("Carwash",500));
        availableService.add(new Service("Oil change",700));
        availableService.add(new Service("Wheel Alignment",300));
        availableService.add(new Service("Tyre Replacement",3000));
        availableService.add(new Service("Puncture",50));

    }
    public void addCustomer(String name,String phone,String carNumber,String model)
    {
        Car car = new Car(carNumber,model);
        Customer customer = new Customer(name,phone,car);
        customersMap.put(carNumber,customer);
        System.out.println("customer added succefully!");
    }

    public void createInvoice(String carNumber)
    {
      if(!customersMap.containsKey(carNumber))
      {
          System.out.println("no customer found ="+carNumber);
          return;
      }
        Scanner sc = new Scanner(System.in);
        Customer customer = customersMap.get(carNumber);
        Invoice invoice = new Invoice(customer);

        System.out.println("Avilable services:");
        for(int i=0;i<availableService.size();i++)
        {
            System.out.println((i+1)+"."+availableService.get(i).getName()+"-"+availableService.get(i).getPrice());
        }

        while(true)
        {
            System.out.println("Enter services number to add(0 to finish):");
            int choice=sc.nextInt();
            if(choice==0) break;
            if(choice>0 && choice<=availableService.size())
            {
                 invoice.addService(availableService.get(choice-1));
                 System.out.println("service done");
            }
            else
            {
                    System.out.println("Invalid chioce");

            }
        }
        invoice.printInvoice();
    }

}

