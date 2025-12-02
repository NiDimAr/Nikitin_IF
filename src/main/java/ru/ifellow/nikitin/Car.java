package ru.ifellow.nikitin;



public abstract class Car {

    private String model;
    private int year;
    private String transmission;
    private String color;
    private double engineCapacity; // объем двигателя
    private int enginePower; // мощность двигателя
    private int groundClearance; // клиренс
    private String trim; // комплектация


    public Car(String model, int year, String transmission, String color,
               double engineCapacity, int enginePower, int groundClearance, String trim) {
        this.model = model;
        this.year = year;
        this.transmission = transmission;
        this.color = color;
        this.engineCapacity = engineCapacity;
        this.enginePower = enginePower;
        this.groundClearance = groundClearance;
        this.trim = trim;
    }

    public abstract String getCountry();

    //вывод информации про автомобиль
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

    // Дальше геттеры и сеттеры

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setEngineCapacity(double engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public void setEnginePower(int enginePower) {
        this.enginePower = enginePower;
    }

    public void setTrim(String trim) {
        this.trim = trim;
    }

    public void setGroundClearance(int groundClearance) {
        this.groundClearance = groundClearance;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getTransmission() {
        return transmission;
    }

    public String getColor() {
        return color;
    }

    public double getEngineCapacity() {
        return engineCapacity;
    }

    public int getEnginePower() {
        return enginePower;
    }
}


