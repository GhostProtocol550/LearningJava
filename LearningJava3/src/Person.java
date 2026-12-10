public class Person {

    String firstName;
    String lastName;

    Person(String firstName, String lastName)
    {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    void displayName()
    {
        System.out.println(this.firstName + " " + lastName);
    }
}
