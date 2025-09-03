//creating method
class JTC{
    public static void main(String arg[]){
        Method obj = new Method();
        obj.m1();
        int i1 = obj.m2();
        System.out.println("i1 :- "+i1);
        float avg = obj.average(10.23f,45.56f);
        System.out.println("avg :- "+avg);
    }
}
class Method{
    void m1(){
        System.out.println("m1 in Method class");
    }
    int m2(){
        System.out.println("m2 in Method class");
        return 10+20;
    }
    float average(float n1, float n2){
        System.out.println("average(float,float) in Method class");
        float sum = n1+n2;
        return sum/2;
    }
}
