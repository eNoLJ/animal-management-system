package Species;

import Classes.Reptile;
import ability.SpecialAbility;

public class Turtle extends Reptile implements SpecialAbility {

    public Turtle(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("엉금엉금");
    }

    @Override
    public String getType() {
        return "거북이";
    }

    @Override
    public String getAbilityName() {
        return "등껍질에 숨기";
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + "(이)가 등껍질 속으로 숨습니다.");
    }
}
