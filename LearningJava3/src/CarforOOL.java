public class CarforOOL {
    String make = "Chevrolet";
    String model = "Corvette";
    int year = 2026;
    double price = 70000.00;
    boolean isRunning = false;

    void start(){
        isRunning = true;
        System.out.println("You start the engine.");
    }
    void stop(){
        isRunning = false;
        System.out.println("You stop the car.");
    }
    void drive(){
        System.out.println("You drive the " + model + ".");
    }
    void brake(){
        System.out.println("You break the " + model + ".");
    }
}
