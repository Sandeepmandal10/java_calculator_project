import java.util.Scanner;

public class JavaCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean Exit =false;
        while(!Exit){

            System.out.println("1 Addition");
            System.out.println("2 Subtraction");
            System.out.println("3 Multiplication");
            System.out.println("4 Divisions");
          System.out.println("Enter the value of a and b");
          int a=sc.nextInt();
          int b=sc.nextInt();
            System.out.println("Please Select Operation");
            int operation=sc.nextInt();
            sc.nextLine();
           switch (operation){
               case 1: System.out.println(Addition(a,b));
                       break;
               case 2: System.out.println(Subtraction(a,b));
                   break;
               case 3: System.out.println(Multiplication(a,b));
                   break;
               case 4: System.out.println(Divisions(a,b));
                   break;
               default:System.out.println("please Select the correct opertations ");
                      Exit=true;

           }

        }
    }

    public static int Addition(int a,int b){
        return a+b;
    }
    public static int Subtraction(int a,int b){
        return a-b;
    }
    public static int Multiplication(int a,int b){
        return a*b;
    }
    public static int Divisions(int a,int b){
        return a/b;
    }
}
