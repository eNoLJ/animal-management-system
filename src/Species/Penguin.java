package Species;

import Classes.Bird;

public class Penguin extends Bird {

    public Penguin(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("꺅꺅");
    }

    @Override
    public String getType() {
        return "펭귄";
    }
}
