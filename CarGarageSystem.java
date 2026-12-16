import java.util.*;
class Customer{
    String customerName;
    String carNumber;
    String carType;

    public Customer(String customerName,String carNumber,String carType){
        this.customerName=customerName;
        this.carNumber=carNumber;
        this.carType=carType;
    }

    public String getName(){
        return customerName;
    }

    public String getCarNumber(){
        return carNumber;
    }

    public String getCarType(){
        return carType;
    }
}
class Services {
    private int id;
    private String name;
    private int price;

    public Services(int id,String name,int price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    public int getID(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getPrice(){
        return price;
    }
}
class BillCalculator {
    public static int calculateTotal(Services[] services,boolean[] selected){
        int total=0;
        
        for(int i=0;i<services.length;i++){

            if(selected[i]){
                total+=services[i].getPrice();
            }
        }
        return total;
    }
}
public class CarGarageSystem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("🚗 Welcome to the Car Garage System 🚗");

            System.out.println("Enter customer name: ");
            String name=sc.nextLine();

            System.out.println("Enter car number: ");
            String carNumber = sc.nextLine();

            System.out.println("Enter car type (SUV/Sweden/etc): ");
            String carType=sc.nextLine();

            Customer customer=new Customer(name,carNumber,carType);

            Services[] services={
                new Services(1,"Car wash",300),
                new Services(2,"Oil change",400),
                new Services(3,"Brake check",150),
                new Services(4,"Coolant change",200),
                new Services(4,"Full service",1000)
            };

            boolean[] selected=new boolean[services.length];

            while(true){
                System.out.println("\n 🚗 Available Services: ");

                for(Services s:services){
                    System.out.println(s.getID()+". "+s.getName()+"- "+s.getPrice());
                }
                System.out.println("0. Generate Bill");
                System.out.println("Select Services ID: ");
                int choice =sc.nextInt();

                if(choice<0 || choice>services.length){
                    throw new Exception("invalid services selection");
                }

                if(choice==0){
                    int total=BillCalculator.calculateTotal(services,selected);
                    System.out.println("\n----------Final Bill-------------");
                    System.out.println("Customer: "+customer.getName());
                    System.out.println("Car Number: "+customer.getCarNumber());
                    System.out.println("Car Type: "+customer.getCarType());
                    System.out.println("\nServices Availed:");
                    
                    for(int i=0; i<selected.length; i++){

                        if(selected[i]){
                            System.out.println("- "+services[i].getName()+": ₹"+services[i].getPrice());
                        }
                    }
                    System.out.println("---------------------------");
                    System.out.println("Total Amount: "+total);
                    System.out.println("Thank you! Visit Again 🚗");

                    break;
                }
                System.out.println("Services Added: "+services[choice-1].getName());
                selected[choice-1]=true;
            }
        }
        catch(Exception e){
            System.out.println("Error:"+e.getMessage());
        }
        sc.close();
    }
}