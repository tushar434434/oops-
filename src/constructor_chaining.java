//
class chainconstructor{
    public static void main(String arg[]){
        C a1 = new C(10,20);

    }
}
class C{
    C(){
        System.out.println("no-parametrized constructor in A class");
    }
    C(int a){
        this();
        System.out.println("1-parameterized constructor in A class");
    }
    C(int a, int b){
        this(101);
        System.out.println("2-parameterized constructor in A class");
    }
}

