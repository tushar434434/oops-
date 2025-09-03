//in polymorphic state codes can be easily managed
//in this state one form behaves different in different situations
//two types of polymorphism compile time(static) and runtime (dynamic ) polymorphism
//compile time polymorphism can achieve using the feature of method overloading
//method ovewrloading is a feature that can be used to assign a singular name to more than one method
//Prerequisites for application of Method Overloading feature:
//a. Method name must be same for all methods.
//b. Method parameter must be different in all the methods.
//c. Method access modifier and Method return type can be any.
package polymorphism.java;
public class polymorphism {

    public static void main(String arg[]){
        A a1 = new A();
        a1.m1();
        a1.m1(10);
        a1.m1((byte)34);
        a1.m1((short)67);
        a1.m1(10,"JTC");
        a1.m1("JTC",2012);
    }
}
class A{
    void m1(){
        System.out.println("m1() in A class");
    }
    int m1(int a){
        System.out.println("m1(int) in A class");
        return a;
    }
    public void m1(byte b){
        System.out.println("m1(byte) in A class");
    }
    void m1(int a, String s){
        System.out.println("m1(int, String) in A class");
    }
    void m1(String s, int a){
        System.out.println("m1(String, int) in A class");
    }
}


