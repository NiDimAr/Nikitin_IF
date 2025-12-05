package ru.ifellow.nikitin;

import java.util.List;
import java.util.logging.Logger;

public class CarUtils {

    private static final Logger logger = Logger.getLogger(CarUtils.class.getName());

    public static void printCarsAfter2006(List<Car> cars, int minYear) {
        for (Car car : cars) {
            if (car.getYear() > minYear) {
                logger.info("Современная машина:\n" + car.getInfo() + "\n");
            } else {
                logger.warning("Устаревший авто: " + car.getModel() + "\n");
            }
        }
    }


    public static void changeColor(List<Car> cars, String color, String updatedColor) {
        for (Car car : cars) {
            if (car.getColor().equalsIgnoreCase(color)) {
                car.setColor(updatedColor);
            }
        }
    }


    public static void adjustEnginePower(List<Car> cars, int percent) {
        if (percent < 1 || percent > 100) {
            return;
        }

        for (Car car : cars) {
            int newPower = car.getEnginePower() - car.getEnginePower() * percent / 100;
            car.setEnginePower(newPower);
        }
    }
}
