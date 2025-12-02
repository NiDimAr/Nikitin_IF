import ru.ifellow.nikitin.Car;
import ru.ifellow.nikitin.CarUtils;
import ru.ifellow.nikitin.Subclasses.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //It's Main origin
        List<Car> cars = new ArrayList<>();
        cars.add(new Lada("Granta", 2025, "Manual", "White", 1.6, 106, 160, "Standard"));
        cars.add(new Audi("A4", 2010, "Automatic", "Black", 2.0, 190, 140, "Premium"));
        cars.add(new Kia("Sportage", 2005, "Automatic", "Green", 2.4, 180, 170, "Comfort"));
        cars.add(new Suzuki("Vitara", 2018, "Automatic", "Blue", 1.6, 120, 180, "Premium"));
        cars.add(new BMW("X5", 2022, "Automatic", "Silver", 3.0, 340, 210, "Luxury"));
        cars.add(new Lada("Vesta", 2015, "Manual", "Green", 1.8, 122, 165, "Comfort"));
        cars.add(new Audi("Q7", 2007, "Automatic", "White", 3.0, 300, 200, "Premium"));
        cars.add(new Kia("Rio", 2006, "Manual", "Red", 1.4, 100, 150, "Standard"));
        cars.add(new Suzuki("Swift", 2012, "Manual", "Green", 1.2, 95, 140, "Standard"));
        cars.add(new BMW("M3", 2020, "Automatic", "Blue", 3.0, 480, 135, "Sport"));

        CarUtils.changeGreenToRed(cars);
        CarUtils.adjustEnginePower(cars, 10);
        CarUtils.printCarsAfter2006(cars);

    }
}
