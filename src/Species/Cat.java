package Species;

import Classes.Mammal;
import ability.SpecialAbility;

public class Cat extends Mammal implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "스크래칭";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 스크래쳐를 긁습니다.");
    }
}
