package Species;

import Classes.Reptile;
import ability.SpecialAbility;

public class Snake extends Reptile implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "위협 자세";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 몸을 치켜세우고 위협적인 자세를 취합니다.");
    }
}
