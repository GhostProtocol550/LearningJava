public class Learner extends Person{
    double gradePoint;

    Learner(String firstName, String lastName, double gradePoint)
    {
        super(firstName, lastName);
        this.gradePoint = gradePoint;
    }

    void showGradePoint()
    {
        System.out.println(this.firstName + "'s gpa is: " + this.gradePoint);
    }
}
