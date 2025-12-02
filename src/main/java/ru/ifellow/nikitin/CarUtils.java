package ru.ifellow.nikitin;

import java.util.List;

public class CarUtils {

    //метод выборки машин по году
    public static void printCarsAfter2006(List<Car> cars) {
        for (Car car : cars) {
            if (car.getYear() > 2006) {
                System.out.println(car.getInfo());
                System.out.println();
            } else {
                System.out.println(car.getModel() + " - устаревший авто");
                System.out.println();
            }
        }
    }

    // метод меняющий цвет авто
    public static void changeGreenToRed(List<Car> cars) {
        for (Car car : cars) {
            if (car.getColor().equalsIgnoreCase("Green")) {
                car.setColor("Red");
            }
        }
    }

    // метод занижающий мощность
    public static void adjustEnginePower(List<Car> cars, int percent) {
        if (percent < 1 || percent > 100) {
            System.out.println("Ошибка: процент должен быть от 1 до 100");
            return;
        }

        for (Car car : cars) {
            int newPower = car.getEnginePower() - car.getEnginePower() * percent / 100;
            car.setEnginePower(newPower);
        }
    }

}
