import Animals.Animal;
import ability.SpecialAbility;

import java.util.ArrayList;
import java.util.List;

public class Zoo {

    private List<Animal> animals = new ArrayList<Animal>();

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void showAnimals() {
        if (animals.isEmpty()) {
            System.out.println("등록된 동물이 없습니다.");
            return;
        }

        for (int i = 0; i < animals.size(); i++) {
            Animal animal = animals.get(i);
            System.out.println(i + 1 + ". " + animal.getName() + " (" + animal.getType() + ", " + animal.getAge() + "살)");
        }
    }

    public void showAnimalAbility() {
        if (animals.isEmpty()) {
            System.out.println("등록된 동물이 없습니다.");
            return;
        }

        for (int i = 0; i < animals.size(); i++) {
            Animal animal = animals.get(i);
            if (animal instanceof SpecialAbility specialAbility) {
                System.out.println(i + 1 + ". " + animal.getName() + " (" + animal.getType() +") - " + specialAbility.getAbilityName() + " 능력");
            }
        }
    }

    public Animal getAnimalByIndex(int index) {
        try {
            return animals.get(index - 1);
        }  catch (IndexOutOfBoundsException e) {
            System.out.println("잘못된 번호입니다.");
            return null;
        }
    }

    public int  getAnimalsSize() {
        return animals.size();
    }
}
