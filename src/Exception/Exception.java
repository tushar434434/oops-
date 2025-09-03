package Exception;
public class Exception{
    public static void main(String[] args) {
        System.out.println("Hellonhj");
        System.out.println("Hellouihk");
        System.out.println("Hellojoiljil");
        try{
        System.out.println(111/0);
        }
        catch (ArithmeticException e){//unchecked exception
            System.out.println("ArithmeticException e");
        }

        System.out.println("Hellouyg");
        System.out.println("Helloftyftm");

    }
}