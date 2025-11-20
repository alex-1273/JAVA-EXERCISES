public class PetTest {
    public static void main(String[] args) {
        Cat c = new Cat("Pixel", 4, "tabby");
        Dog d = new Dog("Rex", 9, "terrier");

        System.out.println(c);
        System.out.println(d);
//top prints basic name/age, bottom prints 'speak' method
        System.out.println(c.speak());
        System.out.println(d.speak());
    }
}