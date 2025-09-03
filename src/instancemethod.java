

//when we declare a method without static keyword
//instance method works on late binding concept(is always related to an object)
/*class TUSHAR{
    public static  void main(String args[]){
        A a1=new A();
        a1.m1();
        A a2=null;
    }
}
class A{
    int a=10;
    static int b=20;
    void m1(){
        System.out.println("---m1 in A class---");
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
}*/
class instance{
    public static void main(String[] args){
        Student s1=new Student();
        s1.sid=101;
        s1.name="tuwhsea";
        s1.email="tush@";
        Student s2=new Student();
        s2.sid=103;
        s2.name="tudg";
        s2.email="tud@";
        s1.showdetails();
        s2.showdetails();

    }
}
class Student{
    int sid;
    String name;
    String email;
    void showdetails(){
        System.out.println("sid:"+sid+" "+"name:"+name+" "+"email:"+email);
    }
}
