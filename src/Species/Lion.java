package Species;

import Classes.Mammal;

public class Lion extends Mammal {

    public Lion(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("으르렁");
    }

    @Override
    public String getType() {
        return "사자";
    }
}
