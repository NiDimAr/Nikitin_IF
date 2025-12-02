package ru.ifellow.nikitin.Subclasses;

import ru.ifellow.nikitin.Car;

public class Kia extends Car {

    private static final String COUNTRY = "South Korea";

    public Kia(String model, int year, String transmission, String color,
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
