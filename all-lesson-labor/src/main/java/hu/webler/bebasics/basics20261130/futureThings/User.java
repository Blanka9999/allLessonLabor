package hu.webler.bebasics.basics20261130.futureThings;

public class User {
    private static int counter;
    private String firstName;
    private String lastName;

    public static void main(String[] args) {
        User blanka = new User("9999", "Blanka");
        User blenke = new User("1111", "Blenke");
        User blunku = new User("5555", "Blunku");

        userList();

        Printer.print(blanka.toString()); // toString nélkül nem fut le, vagy objektumot kellene beadni a metódusnak.
    }

    // ha nem írok meg másik konstruktort, ez itt van alapértelmezetten: public User() {}
    //public User() {    }

    @Override                     //override nélkül az objektum: hu.webler.bebasics.basics20261130.futureThings.User@a09ee92
    public String toString() {
        return firstName + " " + lastName;
    }

    public User (String firstN, String lastN) {
        this.firstName = firstN;
        this.lastName = lastN;
        counter++;
    }

    public static void userList() {
        System.out.println("Ez a User osztályban egy statikus metódus");
        System.out.println("Userek száma: " + counter);
    }

}
