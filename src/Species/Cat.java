package Species;

import Classes.Mammal;

public class Cat extends Mammal {

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("야옹");
    }

    @Override
    public String getType() {
        return "고양이";
    }
}
