public class Customer {

    private String name;

    private String phoneNo;

    private Car car;


    //Car is class and car is object of car class from car details will come to know about customer so first we should have car class object and then we can create customer class object
    public Customer(String name, String phoneNo, Car car) {
        this.name = name;
        this.phoneNo = phoneNo;
        this.car = car;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public Car getCar() {
        return car;
    }
}
