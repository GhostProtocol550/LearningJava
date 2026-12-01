// thanks to BroCode on yt for the tutorials


import java.util.Arrays;

public class JavaArrays {
    public static void main(String[] args)
    {
        // array = collection of values of the same data type
        String[] fruits = {"apple", "orange", "banana", "coconut"};

        // fruits[0] = "apple"
        // int numOfFruits = fruits.length; finds the number of values

//        for(int i = 0; i < fruits.length; i++)
//        {
//            System.out.print(fruits[i] + " ");
//        }

//        Arrays.sort(fruits);
        Arrays.fill(fruits, "pinapple");
        for (String fruit : fruits) // enhanced for loop/for each loop
        {
            System.out.print(fruit + " ");
        }
    }
}
