package Lab07;

class Animal {
    public void makeSound()
    {
        System.out.println("Animal sounds");
    }
}
class Dog extends Animal{
@Override
    public void makeSound(){
    System.out.println("Woof woof!!");}
}
class Cat extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Meow Meow");}
}
class Cow extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Mowww Mowww");}
}
public class AnimalSounds{
   public static void main(String[] args) {
       Animal a1 = new Dog();
       Animal a2 = new Cat();
       Animal a3 = new Cow();

       a1.makeSound();
       a2.makeSound();
       a3.makeSound();

    }
}
