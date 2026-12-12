// thanks to BroCode on yt for the tutorials

public class GettersAndSetters {
    public static void main(String[] args){

        Car car = new Car("Charger", "Black", -75000);

        car.setColor("Grey");
        car.setPrice(5000);


        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());
    }
}

// They help protect object data and add rules for accessing or modifying them.
// GETTERS = Methods that make a field READABLE.
// SETTERS = Methods that make a field WRITEABLE.
