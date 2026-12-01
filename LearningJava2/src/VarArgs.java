// thanks to BroCode on yt for the tutorials

public class VarArgs {
    public static void main(String[] args)
    {
        System.out.println(average());
    }

    static double average(double... numbers)
    {
        double sum = 0;
        if(numbers.length == 0)
        {
            return 0;
        }

        for(double number : numbers)
        {
            sum += number;
        }
        return sum / numbers.length;
    }
}
// varargs = allow a method to accept a varying # of arguments
//                  makes methods more flexible, no need for overloaded methods
//                  java will pack the arguments into an array
//                  ... (ellipsis)