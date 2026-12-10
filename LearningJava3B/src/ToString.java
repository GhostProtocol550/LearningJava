// thanks to BroCode on yt for the tutorials

public class ToString {
    public static void main(String[] args){

        Car car1 = new Car("Audi", "Modesto", "golden", 2026);
        Car car2 = new Car("Chevrolet", "Corvette", "blue", 2026);

        System.out.println(car1);
        System.out.println(car2);

    }
}

// .toString() = Method inherited from the Object class.
// - Used to return a string representation of an object.
// - By default, it returns a hash code as a unique identifier.
// - It can be overridden to provide meaningful details.
