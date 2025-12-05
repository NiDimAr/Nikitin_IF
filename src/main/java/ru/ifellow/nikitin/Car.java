package ru.ifellow.nikitin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public abstract class Car {

    private String model;
    private int year;
    private String transmission;
    private String color;
    private double engineCapacity;
    private int enginePower;
    private int groundClearance;
    private String trim;

    public abstract String getCountry();

    public String getInfo() {
        return "Model: " + model +
                "\nYear: " + year +
                "\nTransmission: " + transmission +
                "\nColor: " + color +
                "\nEngine capacity: " + engineCapacity + " L" +
                "\nEngine power: " + enginePower + " PS" +
                "\nGround clearance: " + groundClearance + " mm" +
                "\nTrim: " + trim +
                "\nCountry: " + getCountry();
    }
}


