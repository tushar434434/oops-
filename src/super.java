//super() is basically use to invoke immediate super class constructor from the sub class constructor

class Super{
    public static void main(String arg[]){
        Ca c1 = new Ca();
    }
}
class A1{
    A1(){
        System.out.println("A() cons in A class");
    }
}
class B1 extends A1{
    B1(){
        System.out.println("B() cons in B class");
    }
}
class Ca extends B1{
    Ca(){
        System.out.println("C() cons in C class");
    }
}

