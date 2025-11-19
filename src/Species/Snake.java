package Species;

import Classes.Reptile;

public class Snake extends Reptile {

    public Snake(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("쉬쉭");
    }

    @Override
    public String getType() {
        return "뱀";
    }
}
