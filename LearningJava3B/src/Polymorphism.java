// thanks to BroCode on yt for the tutorials

public class Polymorphism {
    public static void main(String[] args){

        Automobile automobile = new Automobile();
        Bike bike = new Bike();
        Boat boat = new Boat();

        // can't do Automobile[], Bike[], or Boat[], because not all identify as that
        // use the class that they extend
        Vehicle[] vehicles = {automobile, bike, boat};

        for(Vehicle vehicle : vehicles)
        {
            vehicle.go();
        }
    }
}

// Polymorphism = "POLY-" = "MANY"
// "-MORPH" = "SHAPE"
// Objects can identify as other objects.
// Objects can be treated as objects of a common superclass.
