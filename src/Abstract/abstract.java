//Abstract claas features useful in application devlopment
//abstract method does not contain body
//without body in java we get compilation error
/*
class JTC{
    void m1();
}
//When we define a method without a body then we should declare that method using abstract keyword
package Abstract;
abstract class Abs{
    abstract void m2();
}
we can not create an object of an abstract class.

abstract class A{
	abstract void m1();
	void m2(){
		System.out.println("m2 in A class");
	}
}
class JTC{
	public static void main(String arg[]){
		A a1 = new A();
		a1.m2();
	}
}
When we use an abstract keyword to define a class, that class is incompletely defined.

*/
package Abstract;
class Abstract {
    public static void main(String[] args) {
        Animal ani=null;
        ani=Animal_Factory.getAnimal(Animal_Factory.DOG);
        show(ani);
        ani=Animal_Factory.getAnimal(Animal_Factory.CAT);
        show(ani);
    }
    static void show(Animal ani){
        ani.eating();
        ani.sleeping();
    }
}
abstract class Animal{
    public abstract void eating();
    public abstract void sleeping();
}
abstract class Dog extends Animal{
    public void eating(){
        System.out.println("Dog is eating");
    }
}
class MyDog extends Dog{
    public void sleeping(){
        System.out.println("MyDog is sleeping");
    }
}
abstract class Cat extends Animal{
    public void eating(){
        System.out.println("Cat is eating");
    }
    public void sleeping(){
        System.out.println("Cat is sleeping");
    }
}
class MyCat extends Cat{
}
class Animal_Factory{
    static final int DOG=1;
    static final int CAT=2;
    static Animal getAnimal(int a){
        Animal ani=null;
        if(a==1){
            ani=new MyDog();
        }else if(a==2){
            ani=new MyCat();
        }
        return ani;
    }
}
