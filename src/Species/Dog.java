package Species;

import Classes.Mammal;
import ability.SpecialAbility;

public class Dog extends Mammal implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "공 물어오기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 던진 공을 물어옵니다.");
    }
}
