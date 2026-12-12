public class Salmon implements Prey, Predator{

    @Override
    public void flee(){
        System.out.println("*The salmon is swimming away*");
    }

    @Override
    public void hunt(){
        System.out.println("*The salmon is hunting*");
    }
}
