package oops1_ClassAndObject;
class Dog{
    String name;
    int age;
    String color;

    void bark(){
        System.out.println(name+" is barking");
    }
    void walk(){
        System.out.println(name+" is walking");
    }

}
public class mainClass {
    public static void main(String[] args) {
      Dog d1 = new Dog();
      d1.name = "Tommy";
      d1.bark();

      Dog d2 = new Dog();
      d2.name = "Leo";
      d2.walk();
    }
}
