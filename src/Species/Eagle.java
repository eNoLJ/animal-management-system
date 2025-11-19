package Species;

import Classes.Bird;

public class Eagle extends Bird {

    public Eagle(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("끼이익");
    }

    @Override
    public String getType() {
        return "독수리";
    }
}
