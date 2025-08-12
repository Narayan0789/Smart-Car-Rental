import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                RentalServices rentalService = new RentalServices();

                //Adding some cars
                rentalService.addCar(new Car("Mahindra", "Bolero", 1500));
                rentalService.addCar(new Car("Honda", "City", 1800));
                rentalService.addCar(new Car("Maruti", "Swift", 2600));

                //Getting customer details
                System.out.print("Enter your name: ");
                String name = sc.nextLine();
                System.out.print("Enter your driving license number: ");
                String license = sc.nextLine();
                Customer customer = new Customer(name, license);

                int choices;
                do {
                    System.out.println("\n--- Car Rental Menu ---");
                    System.out.println("1. View Available Cars");
                    System.out.println("2. Rent a Car");
                    System.out.println("3. Return a Car");
                    System.out.println("4. Exit");
                    System.out.print("Enter your choice: ");
                    choices = sc.nextInt();

                    switch (choices) {
                        case 1:
                            rentalService.showAvailableCars();
                            break;
                        case 2:
                            rentalService.showAvailableCars();
                            System.out.print("Select car number: ");
                            int carChoice = sc.nextInt() - 1;
                            System.out.print("Enter number of days: ");
                            int days = sc.nextInt();
                            rentalService.rentCar(carChoice, customer, days);
                            break;
                        case 3:
                            System.out.print("Enter car number to return: ");
                            int returnChoice = sc.nextInt() - 1;
                            rentalService.returnCar(returnChoice);
                            break;
                        case 4:
                            System.out.println("Thank you for using the Car Rental System!");
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                } while (choices != 4);
                sc.close();
            }
        }
