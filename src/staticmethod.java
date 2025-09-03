//Method gets its memory inside the stack area.

//Static method: when we declare method with static keyword
//its works on early binding concept(depends on the class loading)
//we can access only static member from the static method directly
//In order to access any instance member from static method we will first have to create an object of that class.
//We can invoke a static method using three different ways: -
//a. By using the class name.
//b. By using the class reference variable that has null value.
//c. By using the class object
class yut{
    public static void main(String arg[])
    {
       A.m1();
       A a1=null;
       a1.m1();
       A a2=new A();
       a2.m1();
    }
}
class A{
    int a=10;
    static int b=45;
    static void m1(){
        System.out.println("m1 in class A");
        //System.out.println("a :"+a);
        System.out.println("a : "+ new A().a);
        System.out.println("b : "+ b);
    }
}