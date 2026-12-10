public class Employee extends Person{
    int salary;

    Employee(String firstName, String lastName, int salary)
    {
        super(firstName, lastName);
        this.salary = salary;
    }

    void displayEmployeeInfo()
    {
        System.out.println(this.firstName + " " + this.lastName + "'s salary is: " + this.salary + " dollars.");
    }
}
