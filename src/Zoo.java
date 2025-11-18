import java.util.ArrayList;
import java.util.List;

public class Zoo {

    public List<Animal> animals = new ArrayList<Animal>();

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
}
