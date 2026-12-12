// thanks to BroCode on yt for the tutorials

public class Interface {
    public static void main(String[] args){

        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Salmon salmon = new Salmon();

        rabbit.flee();
        hawk.hunt();

        salmon.flee();
        salmon.hunt();
    }
}

// Interface = A blueprint for a class that specifies a set of abstract methods
// - that implementing classes MUST define
// - Supports multiple inheritance-like behavior
