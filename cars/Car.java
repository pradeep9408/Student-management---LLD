package cars;

public class Car {
    String brand;
    String model;
    double speed;

    public Car(String brand, String model, double speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public double getSpeed() {
        return speed;
    }
    
    public void displayCarDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Speed : " + speed);
    }

    public void accelerate(double inc_speed) {
        speed = speed + inc_speed;
        System.out.println("Accelerated by : " + inc_speed + " Km/hr");
    }
    public void brake(double dec_speed) {
        if(dec_speed > speed) {
            System.out.println("Cannot stop the car.");
        }
        else {
            speed = speed - dec_speed;
            System.out.println(" De- Accelerated by : " + dec_speed + " Km/hr");
        }
    }
}
