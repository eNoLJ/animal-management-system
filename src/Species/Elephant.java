package Species;

import Classes.Mammal;
import ability.SpecialAbility;

public class Elephant extends Mammal implements SpecialAbility {

    public Elephant(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("뿌우우");
    }

    @Override
    public String getType() {
        return "코끼리";
    }

    @Override
    public String getAbilityName() {
        return "물 뿌리기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 코로 시원하게 물을 뿜습니다.");
    }
}
