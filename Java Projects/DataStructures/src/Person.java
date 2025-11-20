import java.util.Comparator;

public class Person implements Comparable<Person>{

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() { return this.age; }

    public String getName() { return this.name; }

    public String toString() {
        return this.name + " (" + this.age + ")";
    }

    public int compareTo(Person anotherPerson) {
        return this.age - anotherPerson.getAge();
    }

    public static Comparator<Person> ageComparator = new Comparator<Person>() {
        public int compare(Person p1, Person p2) {
            return p2.getAge() - p1.getAge();
        }
    };

    public static Comparator<Person> nameComparator = new Comparator<Person>() {
        public int compare(Person p1, Person p2) {
            return p2.getName().compareTo(p1.getName());
        }
    };
}
