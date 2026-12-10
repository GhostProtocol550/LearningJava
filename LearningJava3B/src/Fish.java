public class Fish extends Animal{

    @Override // overring Animal class's move method for Fish only
    void move()
    {
        System.out.println("This animal is swimming.");
    }

}
