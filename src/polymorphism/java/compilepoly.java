//to achieve run time polymorphism we have to dynamic dispatch and method overriding
//dynamic dispatch is a process to store sub class object reference into the super type reference variable;
//Method-Overriding feature is applied on a method in super class, so as to get its new implementation in the sub class.
package polymorphism.java;
class Runtime{
    public static void main(String arg[]){
        new A1().m11();
        new B().m11();
        new D().m11(10);
    }
}
class A1{
    void m11(){
        System.out.println("m1 in A class");
    }
}
class B extends A{
    void m11(){
        System.out.println("m1 in B class");
    }
}
class C extends A{
	/*int m1(){ error :-  return type int is not compatible with void
		return 10;
	}*/
}
class D extends A{
    void m11(int a){
        System.out.println("m1(int) in A class");
    }
}
