// thanks to BroCode on yt for the tutorials

public class SuperKeyword {
    public static void main(String[] args){

        Person person = new Person("Harry", "Potter");
        Learner learner = new Learner("Tom", "Riddle", 4.52);
        Employee employee = new Employee("Tyren", "Phoeun", 5000);

        employee.displayEmployeeInfo();

    }
}

// super = refers to the parent class (subclass <- superclass)
// - used in constructors and method overriding
// - calls the parent constructor to initialize attributes
