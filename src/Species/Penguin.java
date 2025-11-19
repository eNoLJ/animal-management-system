package Species;

import Classes.Bird;
import ability.SpecialAbility;

public class Penguin extends Bird implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "헤엄치기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 물속에서 신나게 헤엄칩니다.");
    }
}
