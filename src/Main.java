import Animals.Animal;
import Species.*;
import ability.SpecialAbility;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        Zoo zoo = new Zoo();

        while (running) {
            showMenu();
            int choice = readInt(scanner, "메뉴를 선택해 주세요: ");

            switch (choice) {
                case 1:
                    registerAnimal(scanner, zoo);
                    break;
                case 2:
                    zoo.showAnimals();
                    break;
                case 3:
                    playAnimal(scanner, zoo);
                    break;
                case 4:
                    feedAnimal(scanner, zoo);
                    break;
                case 5:
                    showAnimalStatus(scanner, zoo);
                    break;
                case 6:
                    hearAnimalSound(scanner, zoo);
                    break;
                case 7:
                    userSpecialAbility(scanner, zoo);
                    break;
                case 8:
                    System.out.println("사육사 관리");
                    break;
                case 9:
                    zoo.showStatistics();
                    break;
                case 10:
                    System.out.println("프로그램을 종료합니다.");
                    running = false;
                    break;
                default:
                    System.out.println("잘못된 메뉴입니다. 다시 선택하세요.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("1. 동물 등록");
        System.out.println("2. 동물 목록 보기");
        System.out.println("3. 동물과 놀기");
        System.out.println("4. 먹이주기");
        System.out.println("5. 동물 상태 확인");
        System.out.println("6. 울음소리 듣기");
        System.out.println("7. 특별 능력 사용");
        System.out.println("8. 사육사 관리");
        System.out.println("9. 통계 보기");
        System.out.println("10. 종료");
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return scanner.nextInt();
            } catch(InputMismatchException e) {
                System.out.println("숫자를 입력해 주세요.");
                scanner.nextLine();
            }
        }
    }

    private static void registerAnimal(Scanner scanner, Zoo zoo) {
        System.out.print("동물 이름을 입력하세요: ");
        String name = scanner.next();
        int age = readInt(scanner, "동물 나이를 입력하세요: ");
        System.out.println("동물 종류를 선택하세요:");
        System.out.println("1. 강아지");
        System.out.println("2. 고양이");
        System.out.println("3. 독수리");
        System.out.println("4. 펭귄");
        System.out.println("5. 사자");
        System.out.println("6. 코끼리");
        System.out.println("7. 뱀");
        System.out.println("8. 거북이");

        int animalType = readInt(scanner, "선택: ");
        Animal animal;

        switch (animalType) {
            case 1:
                animal = new Dog(name, age);
                break;
            case 2:
                animal = new Cat(name, age);
                break;
            case 3:
                animal = new Eagle(name, age);
                break;
            case 4:
                animal = new Penguin(name, age);
                break;
            case 5:
                animal = new Lion(name, age);
                break;
            case 6:
                animal = new Elephant(name, age);
                break;
            case 7:
                animal = new Snake(name, age);
                break;
            case 8:
                animal = new Turtle(name, age);
                break;
            default:
                System.out.println("잘못된 동물 종류입니다. 등록을 취소합니다.");
                return;
        }
        zoo.addAnimal(animal);
        System.out.println(animal.getName() + " (" + animal.getType() + ", " + animal.getAge() + "살) (이)가 등록되었습니다.");
    }

    private static void playAnimal(Scanner scanner, Zoo zoo) {
        zoo.showAnimals();
        if (zoo.getAnimalsSize() == 0) {
            return;
        }

        int index = readInt(scanner, "함께 놀 동물을 선택하세요: ");
        Animal animal = zoo.getAnimalByIndex(index);

        if (animal == null) {
            return;
        }

        animal.play();
    }

    private static void feedAnimal(Scanner scanner, Zoo zoo) {
        zoo.showAnimals();
        if (zoo.getAnimalsSize() == 0) {
            return;
        }

        int index = readInt(scanner, "먹이를 줄 동물을 선택하세요: ");
        Animal animal = zoo.getAnimalByIndex(index);

        if (animal == null) {
            return;
        }

        animal.feed();
    }

    private static void showAnimalStatus(Scanner scanner, Zoo zoo) {
        zoo.showAnimals();
        if (zoo.getAnimalsSize() == 0) {
            return;
        }

        int index = readInt(scanner, "상태를 확인할 동물을 선택하세요: ");
        Animal animal = zoo.getAnimalByIndex(index);

        if (animal == null) {
            return;
        }

        animal.showStatus();
    }

    private static void hearAnimalSound(Scanner scanner, Zoo zoo) {
        zoo.showAnimals();
        if (zoo.getAnimalsSize() == 0) {
            return;
        }

        int index = readInt(scanner, "울음소리를 들을 동물을 선택하세요: ");
        Animal animal = zoo.getAnimalByIndex(index);

        if (animal == null) {
            return;
        }

        animal.makeSound();
    }

    private static void userSpecialAbility(Scanner scanner, Zoo zoo) {
        zoo.showAnimalAbility();
        if (zoo.getAnimalsSize() == 0) {
            return;
        }

        int index = readInt(scanner, "특별 능력을 사용할 동물을 선택하세요: ");
        Animal animal = zoo.getAnimalByIndex(index);

        if (animal == null) {
            return;
        }

        if (animal instanceof SpecialAbility specialAbility) {
            specialAbility.useAbility();
        } else {
            System.out.println("특별 능력이 없습니다.");
        }
    }
}
