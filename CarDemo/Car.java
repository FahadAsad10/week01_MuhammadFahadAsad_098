
public class Car {

    // Attributes
    private String brand;
    private String color;
    private int speed;
    private boolean engineOn;

    // New attributes
    private int fuelLevel;
    private int gear;

    // Constructor
    public Car() {
        this.brand = "Unknown";
        this.color = "White";
        this.speed = 0;
        this.engineOn = false;
        this.fuelLevel = 100;
        this.gear = 0;
    }

    public void setDetails(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public void startEngine() {
        if (!engineOn) {
            engineOn = true;
            System.out.println(brand + " engine started.");
        }
    }

    public void stopEngine() {
        speed = 0;
        gear = 0;
        engineOn = false;
        System.out.println(brand + " engine stopped.");
    }

    public void drive() {
        if (engineOn) {
            speed = 30;
            gear = 1;
            fuelLevel -= 5;
            System.out.println(brand + " is driving.");
        } else {
            System.out.println("Start the engine first.");
        }
    }

    public void moveFast() {
        if (engineOn) {
            speed += 40;
            gear = 4;
            fuelLevel -= 10;
            System.out.println(brand + " is moving fast.");
        } else {
            System.out.println("Engine is OFF.");
        }
    }

    public void moveSlow() {
        if (engineOn) {
            speed = 20;
            gear = 2;
            System.out.println(brand + " is moving slowly.");
        }
    }

    public void moveLeft() {
        if (engineOn)
            System.out.println(brand + " turned left.");
    }

    public void moveRight() {
        if (engineOn)
            System.out.println(brand + " turned right.");
    }

    // Creative feature
    public void turboMode() {
        if (engineOn) {
            speed += 60;
            fuelLevel -= 20;
            System.out.println("Turbo Mode Activated!");
        }
    }

    public void displayState() {
        System.out.println("Brand      : " + brand);
        System.out.println("Color      : " + color);
        System.out.println("Speed      : " + speed + " km/h");
        System.out.println("Fuel Level : " + fuelLevel + "%");
        System.out.println("Gear       : " + gear);
        System.out.println("Engine On  : " + engineOn);
        System.out.println("-------------------------");
    }
}







