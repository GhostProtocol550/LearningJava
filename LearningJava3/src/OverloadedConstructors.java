// thanks to BroCode on yt for the tutorials

public class OverloadedConstructors {
    public static void main(String[] args){

        User user1 = new User("GhostProtocol");
        User user2 = new User("MrMumbo", "MrMumbo@gmail.com");
        User user3 = new User("Ave_Rage1987", "true@sus.com", 21);
        User user4 = new User();
        System.out.println(user1.userName);
        System.out.println(user1.email);
        System.out.println(user1.age);
        System.out.println();

        System.out.println(user2.userName);
        System.out.println(user2.email);
        System.out.println(user2.age);
        System.out.println();

        System.out.println(user3.userName);
        System.out.println(user3.email);
        System.out.println(user3.age);
        System.out.println();

        System.out.println(user4.userName);
        System.out.println(user4.email);
        System.out.println(user4.age);
    }
}
// overloaded constructors = allows a class to have multiple constructors
// - with different parameter lists
// - enables objects to be initialized in different ways
