import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList <Vehicle> RentedVehicles = new ArrayList<>();


        System.out.println("Vehicle Rental System");





                Boolean flag = true;
    while(flag){
        System.out.println(" 1.Rent a Car ");
        System.out.println(" 2.Rent a Bike ");
        System.out.println(" 3.Rent a Truck ");
        System.out.println(" 4.View Rented Vehicles");
        System.out.println(" 5.Exit");

        System.out.println("Enter yor choice");
        int number= input.nextInt();
        switch (number) {
            case 1:
                input.nextLine();
                System.out.println("Enter Car Model :");
                String model =input.nextLine();

                System.out.println("Enter Rental Days :");
                int Rentaldays = input.nextInt();

                Vehicle cr1 = new Car(model,Rentaldays);
                RentedVehicles.add(cr1); //
                cr1.displayDetails();




                break;

            case 2:
                input.nextLine();
                System.out.print("Enter Bike Brand :");
                String bikebrand = input.nextLine();
                System.out.print("Enter Hourly :");
                int hourly = input.nextInt();


                Vehicle bike1 = new Bike(bikebrand,hourly);
                RentedVehicles.add(bike1);
                bike1.displayDetails();

                break;

            case 3:
                input.nextLine();
                System.out.print("Enter Truck Type :");
                String TruckType = input.nextLine();
                System.out.println("Enter Week :");
                int week=input.nextInt();

                Vehicle truck1 = new Truck(TruckType,week);
                RentedVehicles.add(truck1);
                truck1.displayDetails();
                break;

            case 4:
                //1 //2 /1
                for(Vehicle e:RentedVehicles){     //
                    e.displayDetails();
                }
                break;
            case 5:
                System.out.println("Thank you for using Vehicle Rental System");
                flag=false;
        }







        }




        }
    }
