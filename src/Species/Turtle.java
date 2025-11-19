package Species;

import Classes.Reptile;

public class Turtle extends Reptile {

    public Turtle(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("엉금엉금");
    }

    @Override
    public String getType() {
        return "거북이";
    }
}
