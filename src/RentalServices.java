import java.util.ArrayList;
import java.util.List;

public class RentalServices {
    private List<Car> cars;

    public RentalServices() {
        cars = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void showAvailableCars() {
        System.out.println("\n Available Cars ");
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).isAvailable()) {
                System.out.println((i + 1) + ". " + cars.get(i));
            }
        }
    }

    public void rentCar(int carIndex, Customer customer, int days) {
        if (carIndex >= 0 && carIndex < cars.size()) {
            Car car = cars.get(carIndex);
            if (car.isAvailable()) {
                car.rent();
                double totalCost = car.getPricePerDay() * days;
                System.out.println("Car rented successfully to " + customer.getName());
                System.out.println("Total cost: Rs." + totalCost);
            } else {
                System.out.println("Sorry, this car is already rented.");
            }
        } else {
            System.out.println("Invalid Car Selection.");
        }
    }

    public void returnCar(int carIndex) {
        if (carIndex >= 0 && carIndex < cars.size()) {
            Car car = cars.get(carIndex);
            car.returnCar();
            System.out.println("Car returned Successfully.");
        } else {
            System.out.println("Invalid car Selection.");
        }
    }
}
