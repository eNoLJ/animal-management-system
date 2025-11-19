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

    public void showStatistics() {
        if (animals.isEmpty()) {
            System.out.println("등록 된 동물이 없습니다.");
            return;
        }

        System.out.println("=== 동물원 통계 ===");
        System.out.println("- 전체 동물 수: " + animals.size());

        int sumHappiness = 0;
        List<Animal> hungryAnimals = new ArrayList<>();
        List<Animal> happiestAnimal = new ArrayList<>();

        for (int i = 0; i < animals.size(); i++) {
            sumHappiness += animals.get(i).getHappiness();

            if (animals.get(i).getHunger() >= 80) {
                hungryAnimals.add(animals.get(i));
            }
                // [길란 50, 길리안 60]
            if (i == 0) {
                happiestAnimal.add(animals.get(i));
            } else {
                if (animals.get(i).getHappiness() > happiestAnimal.get(0).getHappiness()) {
                    happiestAnimal.clear();
                    happiestAnimal.add(animals.get(i));
                } else if (animals.get(i).getHappiness() == happiestAnimal.get(0).getHappiness()) {
                    happiestAnimal.add(animals.get(i));
                }
            }
        }

        System.out.println("평균 행복도: "  + sumHappiness/animals.size());

        StringBuilder hungryAnimalsString = new StringBuilder();
        for (int i = 0; i < hungryAnimals.size(); i++) {
            if (i + 1 == hungryAnimals.size()) {
                hungryAnimalsString.append(hungryAnimals.get(i).getType())
                        .append("(")
                        .append(hungryAnimals.get(i).getName())
                        .append(")");
            } else {
                hungryAnimalsString.append(hungryAnimals.get(i).getType())
                        .append("(")
                        .append(hungryAnimals.get(i).getName())
                        .append("), ");
            }
        }
        if (!hungryAnimalsString.isEmpty()) {
            System.out.println("배고픈 동물: " + hungryAnimalsString);
        } else {
            System.out.println("배고픈 동물이 없습니다.");
        }

        StringBuilder happiestAnimalsString = new StringBuilder();
        for (Animal animal : happiestAnimal) {
            happiestAnimalsString.append(animal.getType())
                    .append("(")
                    .append(animal.getName())
                    .append(") - 행복도 ")
                    .append(animal.getHappiness())
                    .append("\n");
        }
        System.out.println("가장 행복한 동물: " + happiestAnimalsString);
    }
}
