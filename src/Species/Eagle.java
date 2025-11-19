package Species;

import Classes.Bird;
import ability.SpecialAbility;

public class Eagle extends Bird implements SpecialAbility {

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

    @Override
    public String getAbilityName() {
        return "날기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 하늘 높이 날아올랐습니다.");
    }
}
