package Animals;

public abstract class Animal {

    private String name;

    private int age;

    private int hunger;

    private int happiness;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        this.hunger = 80;
        this.happiness = 50;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public void feed() {
        hunger -= 10;
        if (hunger < 0) {
            hunger = 0;
        }
        System.out.println(name + "에게 먹이를 줬습니다. (배고픔: " + hunger + ")" );
    }

    public void play() {
        happiness += 10;
        if (happiness > 100) {
            happiness = 100;
        }
        System.out.println(name + "와(과) 놀아줬습니다. (행복도: " + happiness + ")");
    }

    public void showStatus() {
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);
        System.out.println("배고픔: " + hunger);
        System.out.println("행복도: " + happiness);
    }

    public abstract void makeSound();

    public abstract String getType();
}
