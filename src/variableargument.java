// variable argument works on one d array concept
//stores argument using index representation

class Argument{
    public static void main(String arg []){
        Ar obj = new Ar();
        obj.m1();
        obj.m1(10);
        obj.m1(10,20);
        obj.m1(10,20,30,40,50,60,70,80,90);
        String ar1[] = {"Welcome","To","JTC","Tutorial"};
        obj.m1(ar1);
        obj.m1("Hello",10,20,30,40);
    }
}
class Ar{
    void m1(){
        System.out.println("m1() in A class");
    }
    void m1(int a){
        System.out.println("m1(int) in A class");
        System.out.println("a :- "+a);
    }
    void m1(int a, int b){
        System.out.println("m1(int,int) in A class");
        System.out.println("a :- "+a);
        System.out.println("b :- "+b);
    }
    void m1(int ... a){
        System.out.println("m1(int ... a) in A class");
        for(int i = 0; i <= a.length-1; i++){
            System.out.println("Index :- "+i +" Value :- "+a[i]);
        }
    }
    void m1(String a[]){
        System.out.println("m1(int a[]) in A class");
        for(int i = 0; i <= a.length-1; i++){
            System.out.println("Index :- "+i +" Value :- "+a[i]);
        }
    }
    void m1(String s,int ... a){
        System.out.println("m1(String s, int ... a) in A class");
        System.out.println("s :- "+s);
        for(int i = 0; i <= a.length-1; i++){
            System.out.println("Index :- "+i +" Value :- "+a[i]);
        }
    }
	/*void m1(int ... a, String s){
		// Not Allowed
	}*/
}
