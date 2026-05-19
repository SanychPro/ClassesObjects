package app;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("John", 30, "Інженер");
        Person person2 = new Person("Mary", 25, "Вчитель");
        Person person3 = new Person("Bob", 35, "Лікар");
        Person person4 = new Person("Alice", 28, "Архітектор");

        System.out.print("1. ");
        person.printInfo();
        System.out.print("   ");
        person2.printInfo();
        System.out.print("   ");
        person3.printInfo();
        System.out.println();

        System.out.print("2. ");
        person4.printInfo();
        System.out.println("   (Після оновлення професії)");
        person4.setJob("Дизайнер");
        System.out.print("   ");
        person4.printInfo();
    }
}
