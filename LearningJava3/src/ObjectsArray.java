// thanks to BroCode on yt for the tutorials

public class ObjectsArray {
    public static void main(String[] args){

//        Car car1 = new Car("Aventador", "Golden");
//        Car car2 = new Car("Urus", "Red");
//        Car car3 = new Car("Temerario", "Blue");

        // anonymous objects
        Car[] cars = {new Car("Aventador", "Golden"),
                      new Car("Urus", "Red"),
                      new Car("Temetario", "Blue")};

        for(Car car : cars) // for each car object, go through the cars list
        {
            car.color = "black";
        }
        for (Car car : cars)
        {
            car.driveCar();
        }
    }

}
