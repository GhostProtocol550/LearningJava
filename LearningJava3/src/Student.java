public class Student {
    String name;
    int age;
    double GPA;
    boolean isEnrolled;

    Student(String name, int age, double GPA){
        this.name = name;
        this.age = age;
        this.GPA = GPA;
        isEnrolled = true;
    }

    void study ()
    {
        System.out.println(this.name + " is studying.");
    }
}
