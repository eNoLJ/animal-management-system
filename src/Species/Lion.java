package Species;

import Classes.Mammal;
import ability.SpecialAbility;

public class Lion extends Mammal implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "포효하기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 큰 소리로 포효합니다.");
    }
}
