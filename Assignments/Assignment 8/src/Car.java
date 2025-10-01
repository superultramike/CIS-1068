public class Car {

    // String make, model;
    // int year;
    // double MPG, milesDriven, fuelCapacity, fuelRemaining;
    
    private String make, model;
    private int year;
    private double MPG, milesDriven, fuelCapacity, fuelRemaining;
    
    public Car(String make, String model, int year, double MPG, double milesDriven, double fuelCapacity, double fuelRemaining){
    this.make = make;
        this.model = model;
        this.year = year;
        this.MPG = MPG;
        this.milesDriven = milesDriven;
        this.fuelCapacity = fuelCapacity;
        this.fuelRemaining = fuelRemaining;
        
    // public Car(String make_, String model_, int year_, double MPG_, double milesDriven_, double fuelCapacity_, double fuelRemaining_) { // Constructor
    //     make = make_;
    //     model = model_;
    //     year = year_;
    //     MPG = MPG_;
    //     milesDriven = milesDriven_;
    //     fuelCapacity = fuelCapacity_;
    //     fuelRemaining = fuelRemaining_;
        
        
    }

    // Adds up to g gallons of gas to the fuel tank
    // BUT not more than the car's fuel capacity.
    public void fillTank(double g) {
        if ((fuelRemaining + g) > fuelCapacity)
            fuelRemaining = fuelCapacity;
        else
            fuelRemaining += g;
    }

    // simulates driving m miles in the car and:
    // 1) adding to the total number of miles driven
    // 2) reducing the amount of gas in the car according to this car's average MPG
    public void drive(double m) { 
        // TODO: Ensure someone can't drive more than they have fuel capacity
        milesDriven += m;
        fuelRemaining -= (m / MPG);
    }
    
  
    //returns a String representation of the car.
    public String toString() {
        StringBuilder outputStr = new StringBuilder();

        outputStr.append("\nMake: ").append(make)
                .append("\nModel: ").append(model)
                .append("\nYear: ").append(year)
                .append("\nMPG: ").append(MPG)
                .append("\nMiles Driven: ").append(milesDriven)
                .append("\nFuel Capacity: ").append(fuelCapacity)
                .append("\nFuel Remaining: ").append(fuelRemaining);

        return outputStr.toString();
    }
    
     //returns the amount of fuel left in the tank
    public double getFuelRemaining() {
        return fuelRemaining;
    }

}