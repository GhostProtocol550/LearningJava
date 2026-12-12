// thanks to BroCode on yt for the tutorials

public class PolymorphismWithInterface {
    public static void main(String[] args){

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        // can't do Automobile[], Bike[], or Boat[], because not all identify as that
        // use the class that they extend
        Vehicle[] vehicles = {car, bike, boat};

        for(Vehicle vehicle : vehicles)
        {
            vehicle.go();
        }
    }
    }
