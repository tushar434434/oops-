//special type of method, used to initialize a class level variable
//Constructor name must be same as its class name;
//return type is not allowed in the case of constructor
class constructor{
        public static void main(String arg[]){
            B a1 = new B();
           // B a2 = new B();
            a1.B();//for calling method
        }
    }
    class B{
        B(){
            System.out.println("constructor in A class");
        }
        void B(){
            System.out.println("It is not a constructor it is a method.");
        }
    }