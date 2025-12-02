package ru.ifellow.nikitin.Subclasses;

import ru.ifellow.nikitin.Car;

public class BMW extends Car {

    private static final String COUNTRY = "Germany";

    public BMW(String model, int year, String transmission, String color,
               double engineCapacity, int enginePower, int groundClearance,
               String trim)
    {
        super(model, year, transmission, color, engineCapacity, enginePower, groundClearance, trim);

    }

    @Override
    public String getCountry() {
        return COUNTRY;
    }
}
