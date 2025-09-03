//A process to define a new class using the existing class functionality.
//Using extends keyword, a class can inherit another class.
//Types of Inheritance: -
//1. Simple Inheritance or Single Inheritance
//2. Multiple Inheritance
//3. Multi-Level Inheritance
//4. Hierarchy Inheritance
//5. Hybrid Inheritance
//6. Cyclic Inheritance
class Simple{
    public static void main(String arg[]){
        System.out.println("main in simple");
        D b1=new D();
        b1.m1();
        System.out.println("b1.a:-"+b1.a);
    }
}
class f{
    int a=39;
}
class D extends f{
    void m1(){
        System.out.println("m1 in D class");
        System.out.println("a:"+a);
    }
}