package Species;

import Classes.Mammal;

public class Dog extends Mammal {

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("멍멍");
    }

    @Override
    public String getType() {
        return "강아지";
    }
}
