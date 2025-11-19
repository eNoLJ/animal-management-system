package Species;

import Classes.Mammal;

public class Elephant extends Mammal {

    public Elephant(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("뿌우우");
    }

    @Override
    public String getType() {
        return "코끼리";
    }
}
