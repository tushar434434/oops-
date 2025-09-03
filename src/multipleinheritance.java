//MULTIPLE INHERITANCE:in multiple inheritance a class inherits more than one class at a time
//in java,multiple inheritance can not carry out using classes due to ambiguity problem
//in java using interface we can easily carry out multiple inheritance and solve ambiguity problem
//MULTI LEVEL INHERITANCE
/*class multiple_inheritance{
    public static void main(String arg[]){
        Z z1=new Z();
        System.out.println("z1.a:" +z1.a);
        System.out.println("z1.c:" +z1.b);
        System.out.println("z1.c:" +z1.c);
    }
}
class C1{
    int a=10;
}
class B1 extends C1{
    int b=45;
}
class Z extends B1{
    int c=19;
}*/
//Hierarchy inheritance ,more than one class extends the same class.
//there will be only one immediate super class and many immediate subclasses
class hierarchy{
    public static void main(String arg[]){
        rr r=new rr();
        System.out.println("r.a:"+r.a);
        System.out.println("r.b:"+r.b);
        dd d=new dd();
        System.out.println("d.a:"+d.a);
        System.out.println("d.c:"+d.c);
    }
}
class ss{
    int a=10;
}
class rr extends ss{//both rr and dd extends the same class ss
    int b=45;
}
class dd extends ss{
    int c=33;
}
